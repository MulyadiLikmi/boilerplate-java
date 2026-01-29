package com.pt79.crud_auth.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class MessageUtil {

    @Autowired
    private MessageSource messageSource;

    /**
     * Get a localized message for the given key.
     *
     * @param key the message key
     * @param args optional arguments to format the message
     * @param locale the locale for the message
     * @return the localized message
     */
    public String getMessage(String key, Object[] args, Locale locale) {
        return messageSource.getMessage(key, args, locale);
    }

    /**
     * Get a localized message using the default locale.
     *
     * @param key the message key
     * @param args optional arguments to format the message
     * @return the localized message
     */
    public String getMessage(String key, Object... args) {
        return messageSource.getMessage(key, args, Locale.getDefault());
    }
}
