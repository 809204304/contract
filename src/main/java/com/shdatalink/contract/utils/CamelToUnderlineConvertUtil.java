package com.shdatalink.contract.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Java String、Map String key的驼峰式和下划线互转
 */
public class CamelToUnderlineConvertUtil {

    /**
     * 下划线转驼峰式（String）
     *
     * @param lineString 下划线字符串
     * @param smallCamel true-返回小驼峰,false-大驼峰式
     */
    public static String underlineToCamel(String lineString, boolean smallCamel) {
        if (StringUtils.isBlank(lineString)){
            return null;
        }
        StringBuilder sb = new StringBuilder();
        //字母、数字、下划线
        Pattern pattern = Pattern.compile("([A-Za-z\\d]+)(_)?");
        Matcher matcher = pattern.matcher(lineString);
        while (matcher.find()) {
            String word = matcher.group();
            sb.append(smallCamel && matcher.start() == 0 ?
                    Character.toLowerCase(word.charAt(0)) : Character.toUpperCase(word.charAt(0)));
            int index = word.lastIndexOf("_");
            if (index > 0) {
                sb.append(word.substring(1, index).toLowerCase());
            } else {
                sb.append(word.substring(1).toLowerCase());
            }
        }
        return sb.toString();
    }

    /**
     * 驼峰式转下划线（String）
     *
     * @param camelString 驼峰式字符串
     */
    public static String camelToUnderline(String camelString) {
        if (StringUtils.isBlank(camelString)){
            return null;
        }
        camelString = String.valueOf(camelString.charAt(0)).toUpperCase().concat(camelString.substring(1));
        StringBuilder sb = new StringBuilder();
        //字母、数字、下划线
        Pattern pattern = Pattern.compile("[A-Z]([a-z\\d]+)?");
        Matcher matcher = pattern.matcher(camelString);
        while (matcher.find()) {
            String word = matcher.group();
            sb.append(word.toLowerCase());
            sb.append(matcher.end() == camelString.length() ? "" : "_");
        }
        return sb.toString();
    }

    /**
     * 下划线转驼峰式（Map）
     */
    public static Map<String, Object> underlineToCamel(Map<String, Object> map) {
        Map<String, Object> newMap = new HashMap<>();
        Iterator<Map.Entry<String, Object>> iterator = map.entrySet().iterator();
        Map.Entry<String, Object> entry;
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (null != entry.getKey()) {
                newMap.put(underlineToCamel(entry.getKey(), true), entry.getValue());
            }
            iterator.remove();
        }
        return newMap;
    }

    /**
     * 驼峰式转下划线（Map）
     */
    public static Map<String, Object> camelToUnderline(Map<String, Object> map) {
        Map<String, Object> newMap = new HashMap<>();
        Iterator<Map.Entry<String, Object>> iterator = map.entrySet().iterator();
        Map.Entry<String, Object> entry;
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (null != entry.getKey()) {
                newMap.put(camelToUnderline(entry.getKey()), entry.getValue());
            }
            iterator.remove();
        }
        return newMap;
    }

    public static void main(String[] args) {
        System.out.println(underlineToCamel("Justin_qin_jj", false));
        System.out.println(camelToUnderline("JustinQinJj"));
        Map<String, Object> map = new HashMap<String, Object>();
        map.put("yourName", "Justin");
        map.put("yourSex", "男");
        map.put("youreAge", 22);
        Map<String, Object> camelToUnderlineMap = camelToUnderline(map);
        System.out.println(camelToUnderlineMap.toString());
        Map<String, Object> underlineToCamelMap = underlineToCamel(camelToUnderlineMap);
        System.out.println(underlineToCamelMap.toString());
    }
}
