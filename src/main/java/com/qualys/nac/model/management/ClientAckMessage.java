/*
 * Copyright 2012-2015 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.Action;
import lombok.*;

import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
public class ClientAckMessage {

    @NonNull
    @Setter
    private UUID id;

    @NonNull
    @Setter
    private Long timestamp;

    private String customerUuid;

    @NonNull
    private JobStatus status;

    private String message;

    private Action action;

    public void setCustomerUuid(String customerUuid) {
        this.customerUuid = customerUuid;
    }
    public void setStatus( JobStatus status) {
        if (null == status) {
            throw new NullPointerException("status can't be null");
        }
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setAction(Action action) {
        this.action = action;
    }

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
