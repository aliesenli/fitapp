package com.example.fitapp.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserStore {

    public static final List<String> logins = new ArrayList<>(Arrays.asList("<anonymous>", "admin"));

    public static final String PREF_FILE = "fitapp_prefs";
    public static final String KEY_CURRENT_USER = "current_user";
    public static final String DEFAULT_USER = "<anonymous>";
}
