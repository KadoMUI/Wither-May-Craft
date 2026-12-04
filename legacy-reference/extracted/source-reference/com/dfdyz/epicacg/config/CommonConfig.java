/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package com.dfdyz.epicacg.config;

import com.dfdyz.epicacg.config.CommonConfigValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class CommonConfig {
    public static final Gson GSON = new GsonBuilder().create();
    public static final CommonConfigValue Values = new CommonConfigValue();
}

