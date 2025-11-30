package com.moneyfarm.sections.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MFAMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAMode;", "", "<init>", "(Ljava/lang/String;I)V", "BindDevice", "RegisterDevice", "RegisterDevicePushOnly", "RegisterDeviceSmsOnly", "RegisterDeviceAfterSignIn", "RegisterDeviceAfterSignUp", "RemoveDevice", "Login", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MFAMode[] $VALUES;
    public static final MFAMode BindDevice = new MFAMode("BindDevice", 0);
    public static final MFAMode RegisterDevice = new MFAMode("RegisterDevice", 1);
    public static final MFAMode RegisterDevicePushOnly = new MFAMode("RegisterDevicePushOnly", 2);
    public static final MFAMode RegisterDeviceSmsOnly = new MFAMode("RegisterDeviceSmsOnly", 3);
    public static final MFAMode RegisterDeviceAfterSignIn = new MFAMode("RegisterDeviceAfterSignIn", 4);
    public static final MFAMode RegisterDeviceAfterSignUp = new MFAMode("RegisterDeviceAfterSignUp", 5);
    public static final MFAMode RemoveDevice = new MFAMode("RemoveDevice", 6);
    public static final MFAMode Login = new MFAMode("Login", 7);

    private static final /* synthetic */ MFAMode[] $values() {
        return new MFAMode[]{BindDevice, RegisterDevice, RegisterDevicePushOnly, RegisterDeviceSmsOnly, RegisterDeviceAfterSignIn, RegisterDeviceAfterSignUp, RemoveDevice, Login};
    }

    public static EnumEntries<MFAMode> getEntries() {
        return $ENTRIES;
    }

    public static MFAMode valueOf(String str) {
        return (MFAMode) Enum.valueOf(MFAMode.class, str);
    }

    public static MFAMode[] values() {
        return (MFAMode[]) $VALUES.clone();
    }

    private MFAMode(String str, int i) {
    }

    static {
        MFAMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
