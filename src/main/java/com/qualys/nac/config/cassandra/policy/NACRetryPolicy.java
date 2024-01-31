package com.qualys.nac.config.cassandra.policy;

import com.datastax.driver.core.*;
import com.datastax.driver.core.exceptions.DriverException;
import com.datastax.driver.core.exceptions.NoHostAvailableException;
import com.datastax.driver.core.policies.RetryPolicy;
import com.qualys.common.logging.service.Logger;
import com.qualys.common.logging.service.LoggingService;
import com.qualys.nac.model.purge.AssetDeletePayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.PostConstruct;

/**
 * Custom NAC {@link RetryPolicy} to be executed on Read, Write Timeout, Unavailable and Request Error.
 */
@Slf4j
public class NACRetryPolicy implements RetryPolicy {

    @Autowired
    private LoggingService loggingService;
    private Logger logger;
    private final int readAttempts;
    private final int writeAttempts;
    private final int unavailableAttempts;

    @PostConstruct
    public void init(){
        logger = loggingService.getLogger(NACRetryPolicy.class);
    }

    /**
     * Instantiate the {@link NACRetryPolicy} with max limit of read, write and unavailable retry attempts.
     *
     * @param readAttempts        Max no. of read attempts.
     * @param writeAttempts       Max no. of write attempts.
     * @param unavailableAttempts Max no. of unavailable attempts.
     */
    public NACRetryPolicy(int readAttempts, int writeAttempts, int unavailableAttempts) {
        this.readAttempts = readAttempts;
        this.writeAttempts = writeAttempts;
        this.unavailableAttempts = unavailableAttempts;
    }

    @Override
    public RetryDecision onReadTimeout(Statement st, ConsistencyLevel cl, int requiredResponses,
                                       int receivedResponses, boolean dataRetrieved, int nbReadRetry) {
        // nbReadRetry is the number of retry already performed for read operation.
        if (nbReadRetry < readAttempts) {
            //If no. of already performed attempts are less than readAttempts then try next host.
            logger.info("Retrying on next host on onReadTimeout, Retry count [{}] for statement: [{}]",
                    nbReadRetry, st instanceof BoundStatement ? ((BoundStatement) st).preparedStatement().getQueryString() : st);
            // Try the query on the next host using the same consistency level as previous attempt.
            return RetryPolicy.RetryDecision.tryNextHost(cl);
        } else {
            // If all readAttempts are exhausted then no retry should be attempted and an exception should be thrown.
            return RetryDecision.rethrow();
        }
    }

    @Override
    public RetryDecision onWriteTimeout(Statement st, ConsistencyLevel cl, WriteType writeType,
                                        int requiredAcks, int receivedAcks, int nbWriteRetry) {
        // nbWriteRetry is the number of retry already performed for write operation.
        if (nbWriteRetry < writeAttempts) {
            //If no. of already performed attempts are less than writeAttempts then try next host.
            logger.info("Retrying on next host on onWriteTimeout, Retry count [{}] for statement: [{}]",
                    nbWriteRetry, st instanceof BoundStatement ? ((BoundStatement) st).preparedStatement().getQueryString() : st);
            // Try the query on the next host using the same consistency level as previous attempt.
            return RetryDecision.tryNextHost(cl);
        } else {
            // If all writeAttempts are exhausted then no retry should be attempted and an exception should be thrown.
            return RetryDecision.rethrow();
        }
    }

    @Override
    public RetryDecision onUnavailable(Statement st, ConsistencyLevel cl, int requiredReplica,
                                       int aliveReplica, int nbUnavailableRetry) {
        // nbUnavailableRetry is the number of retry already performed for Unavailable operation.
        if (nbUnavailableRetry < unavailableAttempts) {
            //If no. of already performed attempts are less than unavailableAttempts then try next host.
            logger.info("Retrying on next host on onUnavailable, Retry count [{}] for statement: [{}]",
                    nbUnavailableRetry, st instanceof BoundStatement ? ((BoundStatement) st).preparedStatement().getQueryString() : st);
            return RetryDecision.tryNextHost(cl);
        } else {
            // If all unavailableAttempts are exhausted then no retry should be attempted and an exception should be thrown.
            return RetryDecision.rethrow();
        }
    }

    @Override
    public RetryDecision onRequestError(Statement st, ConsistencyLevel cl, DriverException e, int nbReqErrorRetry) {
        // nbReqErrorRetry is the number of retry already performed for Request Error.
        if (!(e instanceof NoHostAvailableException) && nbReqErrorRetry < unavailableAttempts) {
            // If the DriverException is not NoHostAvailableException and no. of already performed attempts are less
            // than unavailableAttempts then try next host.
            logger.info("Retrying on next host on onRequestError, Retry count [{}] for statement: [{}]",
                    nbReqErrorRetry, st instanceof BoundStatement ? ((BoundStatement) st).preparedStatement().getQueryString() : st);
            logger.info("DriverException: ", e);
            return RetryDecision.tryNextHost(cl);
        } else {
            // If all unavailableAttempts are exhausted then no retry should be attempted and an exception should be thrown.
            return RetryDecision.rethrow();
        }
    }

    @Override
    public void init(Cluster cluster) {

    }

    @Override
    public void close() {

    }
}
