package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AssetTypeEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\u0010\u001a\u00020\u00118Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ETF", "MUTUAL_FUND", "STOCK", "BOND", "CERTIFICATE", "RIGHT", "UNKNOWN", "isBond", "", "()Z", "marketOrderDefaultTimeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getMarketOrderDefaultTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AssetTypeEntity implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AssetTypeEntity[] $VALUES;
    private final String key;
    public static final AssetTypeEntity ETF = new AssetTypeEntity("ETF", 0, "etf");
    public static final AssetTypeEntity MUTUAL_FUND = new AssetTypeEntity("MUTUAL_FUND", 1, "mutual-fund");
    public static final AssetTypeEntity STOCK = new AssetTypeEntity("STOCK", 2, InstrumentTradingActivity.PARAM_STOCK_DETAIL);
    public static final AssetTypeEntity BOND = new AssetTypeEntity("BOND", 3, "bond");
    public static final AssetTypeEntity CERTIFICATE = new AssetTypeEntity("CERTIFICATE", 4, "certificate");
    public static final AssetTypeEntity RIGHT = new AssetTypeEntity("RIGHT", 5, "right");
    public static final AssetTypeEntity UNKNOWN = new AssetTypeEntity("UNKNOWN", 6, "unknown");

    /* compiled from: AssetTypeEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ AssetTypeEntity[] $values() {
        return new AssetTypeEntity[]{ETF, MUTUAL_FUND, STOCK, BOND, CERTIFICATE, RIGHT, UNKNOWN};
    }

    public static EnumEntries<AssetTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static AssetTypeEntity valueOf(String str) {
        return (AssetTypeEntity) Enum.valueOf(AssetTypeEntity.class, str);
    }

    public static AssetTypeEntity[] values() {
        return (AssetTypeEntity[]) $VALUES.clone();
    }

    private AssetTypeEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        AssetTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean isBond() {
        return this == BOND;
    }

    public final TradingTimeInForce getMarketOrderDefaultTimeInForce() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1 || i == 2) {
            return TradingTimeInForce.GoodTillCancel;
        }
        return TradingTimeInForce.Day;
    }
}
