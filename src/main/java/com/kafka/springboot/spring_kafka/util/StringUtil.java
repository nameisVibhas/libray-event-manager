package com.kafka.springboot.spring_kafka.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StringUtil {

    public static String cleanse(String text) {
        if(text == null)
            return text;

        text = text.trim();

        if (text.isEmpty() || text.isBlank())
            return text;
        // Remove all non-ascii characters
        text = text.replaceAll("[^\\x00-\\x7F]", "");
        // Remove "/0" from the string
        text = text.replace("\\u0000", "");
        // Remove double quotes only from the beginning and end of the string
        text = text.replaceAll("^\"|\"$", "");
        // Remove all special characters except comma, hyphen, and dot
        text = text.replaceAll("[@!#$%^&*()`:;_+=|<>\"?{}\\[\\]~]", " ");
        // Remove double backslash from the string
        text = text.replace("\\\\", "");
        // Remove multiple backticks from the string
        text = text.replaceAll("`+", " ");

        // Operation with single quotes
        // Removes single quotes between two words (if more than once)
        text = text.replaceAll("'+", "'") // Remove multiple single quotes
                .replaceAll("(^|[^\\d])'(?![\\d])", "$1 ") // Remove single quotes between two words if it appears more than once between words
                .replaceAll("(?<![\\d])'([^\\d]|$)", " $1"); // Remove single quotes between numbers and words if it appears more than once between words
        text = text.replaceAll("\\/{2,}", "") // Remove multiple forward slashes
                .replaceAll("\\s+/", " ")// Remove forward slash before a word and replace with a space
                .replaceAll("/+\\s", " ")// Remove forward slash after a word and replace with a space
                .replaceAll("^/|/$", ""); // remove forward slash from start and end of string
        // Commas
        text = text.replaceAll("\\,{2,}", ",") // Remove multiple commas
                .replaceAll("\\s+,", ", ") // Remove comma before a word and replace with a space
                .replaceAll("^,|,$", "") // remove comma from start and end of string
                .replaceAll("\\,{2,}", ","); // Remove multiple commas

        // Remove from start and end of string
        text = text.trim().replaceAll("^\\.+|\\.+$", "") // Remove . from start and end of string
                .replaceAll("\\s+\\.", ".") // Remove dot before a word and replace with a space
                .replaceAll("\\.\\s+", ". ") // Remove dot after a word and replace with a space
                .replaceAll("\\.{2,}", ""); // Remove multiple dots

        // Remove consecutive hyphens and replace with a single space or hyphen
        text = text.replaceAll("\\-{2,}\\s?", " ");
        // Remove hyphen from start or end of the string
        text.replaceAll("(^|[^\\d])-\\s+", "$1 ")  // Remove hyphen before a word
                .replaceAll("(?<![\\d])-([^\\d]|$)", " $1")  // Remove hyphen after a word
                .replaceAll("\\s+-\\s+", " ")  // Remove hyphens that appear independently in the string
                .replaceAll("^-\\s+|\\s+-$", "") // Remove hyphen from start or end of the string
                .replaceAll("^/|/$", ""); // remove forward slash from start and end of string


        // Remove backslash followed by any delimiter
        text = text.replace("\\u0027", "");
        // Remove .,- or .,- or -., if they appear together in the string
        text = text.replaceAll("(\\. *, *- *)|(\\- *, *\\. *)|(, *\\. *- *)", ",");
        // Remove all consecutive spaces
        text = text.replaceAll("\\. *,|- *,", " ");
        // Remove all extra spaces
        text = text.replaceAll("\\s+", " ");
        // Remove all spaces from start and end of string
        text = text.replaceAll("^\\s+|\\s+$", "");
        text = text.replaceAll("\\s*-\\s*", "-");
        return text.toLowerCase();
    }

    public static boolean isNullOrEmptyOrBlank(String str) {
        return str == null || str.isEmpty() || str.isBlank();
    }
}
