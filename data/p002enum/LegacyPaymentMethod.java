package com.moneyfarm.data.p002enum;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LegacyPaymentMethod.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/enum/LegacyPaymentMethod;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CASH", "DIRECT_DEBIT", "ISA_TRANSFER", "PSD2", "WIRE_TRANSFER", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LegacyPaymentMethod implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LegacyPaymentMethod[] $VALUES;
    public static final LegacyPaymentMethod CASH = new LegacyPaymentMethod("CASH", 0, InvestmentStyleKt.CASH_KEY);
    public static final LegacyPaymentMethod DIRECT_DEBIT = new LegacyPaymentMethod("DIRECT_DEBIT", 1, "directDebit");
    public static final LegacyPaymentMethod ISA_TRANSFER = new LegacyPaymentMethod("ISA_TRANSFER", 2, "isaTransfer");
    public static final LegacyPaymentMethod PSD2 = new LegacyPaymentMethod("PSD2", 3, "psd2");
    public static final LegacyPaymentMethod WIRE_TRANSFER = new LegacyPaymentMethod("WIRE_TRANSFER", 4, "wireTransfer");
    private final String key;

    private static final /* synthetic */ LegacyPaymentMethod[] $values() {
        return new LegacyPaymentMethod[]{CASH, DIRECT_DEBIT, ISA_TRANSFER, PSD2, WIRE_TRANSFER};
    }

    public static EnumEntries<LegacyPaymentMethod> getEntries() {
        return $ENTRIES;
    }

    public static LegacyPaymentMethod valueOf(String str) {
        return (LegacyPaymentMethod) Enum.valueOf(LegacyPaymentMethod.class, str);
    }

    public static LegacyPaymentMethod[] values() {
        return (LegacyPaymentMethod[]) $VALUES.clone();
    }

    private LegacyPaymentMethod(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        LegacyPaymentMethod[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
