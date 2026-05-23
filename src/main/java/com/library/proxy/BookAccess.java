package com.library.proxy;

import com.library.models.User;

/**
 * Proxy target access abstraction.
 */
public interface BookAccess<T> {
    String access(T target, User user);
}

