package com.qualys.nac.util;

import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.osdevicev2.migrate.Attribute;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author prokade
 */
public class AssetAttributeUtil {

    public static void populateAttributes(Map<String, AssetAttribute> assetAttributes, Map<String, Attribute> attributes, String attrName) {
        if (CollectionUtils.isEmpty(assetAttributes))
            return;

        LinkedHashMap<String, AssetAttribute> attributeLinkedHashMap = getSortedValuesByTimestamp(assetAttributes);
        if (!CollectionUtils.isEmpty(attributeLinkedHashMap)) {
            Map.Entry<String, AssetAttribute> currentAttrEntry = attributeLinkedHashMap.entrySet().stream().findFirst().get();
            AssetAttribute currentAttr = currentAttrEntry.getValue();
            Attribute prevAttr = attributes.get(currentAttrEntry.getKey());
            if (null == prevAttr || prevAttr.getTimestamp() < currentAttr.getTimestamp()) {
                attributes.put(attrName, Attribute.builder().name(currentAttrEntry.getKey()).timestamp(currentAttr.getTimestamp()).build());
            }

        }

    }

    public static LinkedHashMap<String, AssetAttribute> getSortedValuesByTimestamp(Map<String, AssetAttribute> attributes) {
        if (CollectionUtils.isEmpty(attributes)) {
            return null;
        }
        return attributes.entrySet().stream()
                .filter(entry -> StringUtils.isNotEmpty(entry.getKey()) && null != entry.getValue() && null != entry.getValue().getTimestamp())
                .sorted(Map.Entry.comparingByValue(Comparator.comparingLong(AssetAttribute::getTimestamp).reversed()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue, LinkedHashMap::new));
    }


    public static Map<String, String> mergeAttributes(Map<String, String> mergeFrom, Map<String, String> mergeInto) {
        if (CollectionUtils.isEmpty(mergeInto))
            return mergeFrom;

        if (CollectionUtils.isEmpty(mergeFrom))
            return mergeInto;

        mergeInto.putAll(mergeFrom);
        return mergeInto;
    }

    public static void mergeMapAttributes(Map<String, Map<String, String>> mergeFrom, Map<String, Map<String, String>> mergeInto) {
        if (null == mergeFrom || null == mergeInto)
            return;
        mergeFrom.forEach((key, value) -> {
            if (mergeInto.containsKey(key)) {
                value = mergeAttributes(value, mergeInto.get(key));
            }
            if (!CollectionUtils.isEmpty(value))
                mergeInto.put(key, value);
        });
    }
}
