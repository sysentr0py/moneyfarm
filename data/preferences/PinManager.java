package com.moneyfarm.data.preferences;

import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PinManager.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/data/preferences/PinManager;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "getPin", "", "storePin", "", PinManager.SH_PREF_PIN, "removePin", "clearPasscodeAlert", "", "usePin", "getPinDelay", "", "setPinDelay", "delay", "isPinPromptEnabled", "setPinPromptDisabled", "removePinPromptPreference", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PinManager {
    public static final String SH_PREF_PIN = "pin";
    public static final String SH_PREF_PIN_DELAY = "pinDelay";
    public static final long SH_PREF_PIN_DELAY_0 = 0;
    public static final long SH_PREF_PIN_DELAY_30 = 30000;
    public static final long SH_PREF_PIN_DELAY_60 = 60000;
    public static final long SH_PREF_PIN_DELAY_NEVER = -1;
    public static final String SH_PREF_SHOW_ENABLE_PASSCODE = "SH_PREF_SHOW_ENABLE_PASSCODE";
    private final SharedPreferences sharedPreferences;

    public PinManager(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final String getPin() {
        String string = this.sharedPreferences.getString(SH_PREF_PIN, "");
        return string == null ? "" : string;
    }

    public final void storePin(String pin) {
        this.sharedPreferences.edit().putString(SH_PREF_PIN, pin).apply();
    }

    public static /* synthetic */ void removePin$default(PinManager pinManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        pinManager.removePin(z);
    }

    public final void removePin(boolean clearPasscodeAlert) {
        this.sharedPreferences.edit().remove(SH_PREF_PIN).remove(SH_PREF_PIN_DELAY).apply();
        if (clearPasscodeAlert) {
            removePinPromptPreference();
        }
    }

    public final boolean usePin() {
        return getPin().length() > 0;
    }

    public final long getPinDelay() {
        return this.sharedPreferences.getLong(SH_PREF_PIN_DELAY, 30000L);
    }

    public final void setPinDelay(long delay) {
        this.sharedPreferences.edit().putLong(SH_PREF_PIN_DELAY, delay).apply();
    }

    public final boolean isPinPromptEnabled() {
        return this.sharedPreferences.getBoolean(SH_PREF_SHOW_ENABLE_PASSCODE, true);
    }

    public final void setPinPromptDisabled() {
        this.sharedPreferences.edit().putBoolean(SH_PREF_SHOW_ENABLE_PASSCODE, false).apply();
    }

    public final void removePinPromptPreference() {
        this.sharedPreferences.edit().remove(SH_PREF_SHOW_ENABLE_PASSCODE).apply();
    }
}
