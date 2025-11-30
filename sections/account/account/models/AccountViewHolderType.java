package com.moneyfarm.sections.account.account.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AbsAccountViewHolderModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "Items", "Footer", "Package", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountViewHolderType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountViewHolderType[] $VALUES;
    public static final AccountViewHolderType Items = new AccountViewHolderType("Items", 0);
    public static final AccountViewHolderType Footer = new AccountViewHolderType("Footer", 1);
    public static final AccountViewHolderType Package = new AccountViewHolderType("Package", 2);

    private static final /* synthetic */ AccountViewHolderType[] $values() {
        return new AccountViewHolderType[]{Items, Footer, Package};
    }

    public static EnumEntries<AccountViewHolderType> getEntries() {
        return $ENTRIES;
    }

    public static AccountViewHolderType valueOf(String str) {
        return (AccountViewHolderType) Enum.valueOf(AccountViewHolderType.class, str);
    }

    public static AccountViewHolderType[] values() {
        return (AccountViewHolderType[]) $VALUES.clone();
    }

    private AccountViewHolderType(String str, int i) {
    }

    static {
        AccountViewHolderType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
