package com.library.proxy;

import com.library.exceptions.UnauthorizedAccessException;
import com.library.models.EBook;
import com.library.models.User;

/**
 * Proxy that restricts EBook access to premium users only.
 */
public class EBookProxy implements BookAccess<EBook> {
    @Override
    public String access(EBook target, User user) {
        if (!user.isPremium()) {
            throw new UnauthorizedAccessException("EBook access is restricted to premium users.");
        }
        return target.getContent();
    }
}

