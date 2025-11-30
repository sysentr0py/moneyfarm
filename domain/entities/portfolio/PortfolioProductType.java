package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.PlatformEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioProductType.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AllianzGbGia", "AllianzGbIsa", "MfmGbGia", "MfmGbIsa", "MfmGbJisa", "MfmGbSipp", "MfmItSellaGiaAdv", "MfmItGiaAdv", "MfmItGiaDis", "MfmItPipDis", "MfmItLifeInsuranceDis", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioProductType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioProductType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String key;
    public static final PortfolioProductType AllianzGbGia = new PortfolioProductType("AllianzGbGia", 0, "allianzGbGia");
    public static final PortfolioProductType AllianzGbIsa = new PortfolioProductType("AllianzGbIsa", 1, "allianzGbIsa");
    public static final PortfolioProductType MfmGbGia = new PortfolioProductType("MfmGbGia", 2, "mfmGbGia");
    public static final PortfolioProductType MfmGbIsa = new PortfolioProductType("MfmGbIsa", 3, "mfmGbIsa");
    public static final PortfolioProductType MfmGbJisa = new PortfolioProductType("MfmGbJisa", 4, "mfmGbJisa");
    public static final PortfolioProductType MfmGbSipp = new PortfolioProductType("MfmGbSipp", 5, "mfmGbSipp");
    public static final PortfolioProductType MfmItSellaGiaAdv = new PortfolioProductType("MfmItSellaGiaAdv", 6, "mfmItSellaGiaAdv");
    public static final PortfolioProductType MfmItGiaAdv = new PortfolioProductType("MfmItGiaAdv", 7, "mfmItGiaAdv");
    public static final PortfolioProductType MfmItGiaDis = new PortfolioProductType("MfmItGiaDis", 8, "mfmItGiaDis");
    public static final PortfolioProductType MfmItPipDis = new PortfolioProductType("MfmItPipDis", 9, "mfmItPipDis");
    public static final PortfolioProductType MfmItLifeInsuranceDis = new PortfolioProductType("MfmItLifeInsuranceDis", 10, "mfmItLifeInsuranceDis");

    private static final /* synthetic */ PortfolioProductType[] $values() {
        return new PortfolioProductType[]{AllianzGbGia, AllianzGbIsa, MfmGbGia, MfmGbIsa, MfmGbJisa, MfmGbSipp, MfmItSellaGiaAdv, MfmItGiaAdv, MfmItGiaDis, MfmItPipDis, MfmItLifeInsuranceDis};
    }

    public static EnumEntries<PortfolioProductType> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioProductType valueOf(String str) {
        return (PortfolioProductType) Enum.valueOf(PortfolioProductType.class, str);
    }

    public static PortfolioProductType[] values() {
        return (PortfolioProductType[]) $VALUES.clone();
    }

    private PortfolioProductType(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        PortfolioProductType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: PortfolioProductType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType$Companion;", "", "<init>", "()V", "from", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: PortfolioProductType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[InvestmentStrategyEntity.values().length];
                try {
                    iArr[InvestmentStrategyEntity.Advisory.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InvestmentStrategyEntity.Discretionary.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[PlatformEntity.values().length];
                try {
                    iArr2[PlatformEntity.GB.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[PlatformEntity.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[PortfolioTypeEntity.values().length];
                try {
                    iArr3[PortfolioTypeEntity.SIPP.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr3[PortfolioTypeEntity.PIP.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr3[PortfolioTypeEntity.JISA.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr3[PortfolioTypeEntity.ISA.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[PortfolioTypeEntity.GIA.ordinal()] = 5;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 6;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioProductType from(PlatformEntity platform, PortfolioTypeEntity portfolioType, InvestmentStrategyEntity investmentStrategy) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            switch (WhenMappings.$EnumSwitchMapping$2[portfolioType.ordinal()]) {
                case 1:
                    return PortfolioProductType.MfmGbSipp;
                case 2:
                    return PortfolioProductType.MfmItPipDis;
                case 3:
                    return PortfolioProductType.MfmGbJisa;
                case 4:
                    return PortfolioProductType.MfmGbIsa;
                case 5:
                    int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
                    if (i == 1) {
                        return PortfolioProductType.MfmGbGia;
                    }
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i2 = investmentStrategy == null ? -1 : WhenMappings.$EnumSwitchMapping$0[investmentStrategy.ordinal()];
                    if (i2 == 1) {
                        return PortfolioProductType.MfmItGiaAdv;
                    }
                    if (i2 != 2) {
                        return null;
                    }
                    return PortfolioProductType.MfmItGiaDis;
                case 6:
                    int i3 = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
                    if (i3 == 1) {
                        return null;
                    }
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return PortfolioProductType.MfmItLifeInsuranceDis;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
