package com.moneyfarm.data.p002enum;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioType.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/enum/PortfolioType;", "Lcom/moneyfarm/domain/KeyEnum;", "Ljava/io/Serializable;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GIA", "ISA", "JISA", "PIP", "SIPP", "SIPPv2", "LIFE_INSURANCE", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioType implements KeyEnum, Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioType[] $VALUES;
    private final String key;
    public static final PortfolioType GIA = new PortfolioType("GIA", 0, "GIA");
    public static final PortfolioType ISA = new PortfolioType("ISA", 1, "ISA");
    public static final PortfolioType JISA = new PortfolioType("JISA", 2, "JISA");
    public static final PortfolioType PIP = new PortfolioType("PIP", 3, "PIP");
    public static final PortfolioType SIPP = new PortfolioType("SIPP", 4, "SIPP");
    public static final PortfolioType SIPPv2 = new PortfolioType("SIPPv2", 5, "SIPPv2");
    public static final PortfolioType LIFE_INSURANCE = new PortfolioType("LIFE_INSURANCE", 6, "LIFEINSURANCE");

    private static final /* synthetic */ PortfolioType[] $values() {
        return new PortfolioType[]{GIA, ISA, JISA, PIP, SIPP, SIPPv2, LIFE_INSURANCE};
    }

    public static EnumEntries<PortfolioType> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioType valueOf(String str) {
        return (PortfolioType) Enum.valueOf(PortfolioType.class, str);
    }

    public static PortfolioType[] values() {
        return (PortfolioType[]) $VALUES.clone();
    }

    private PortfolioType(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        PortfolioType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
