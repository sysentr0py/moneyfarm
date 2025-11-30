package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AssetType.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ETF", "MUTUAL_FUND", "STOCK", "BOND", "CERTIFICATE", "RIGHT", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class AssetType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AssetType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String key;

    @SerializedName("etf")
    @SerialName("etf")
    public static final AssetType ETF = new AssetType("ETF", 0, "etf");

    @SerializedName("mutual-fund")
    @SerialName("mutual-fund")
    public static final AssetType MUTUAL_FUND = new AssetType("MUTUAL_FUND", 1, "mutual-fund");

    @SerializedName(InstrumentTradingActivity.PARAM_STOCK_DETAIL)
    @SerialName(InstrumentTradingActivity.PARAM_STOCK_DETAIL)
    public static final AssetType STOCK = new AssetType("STOCK", 2, InstrumentTradingActivity.PARAM_STOCK_DETAIL);

    @SerializedName("bond")
    @SerialName("bond")
    public static final AssetType BOND = new AssetType("BOND", 3, "bond");

    @SerializedName("certificate")
    @SerialName("certificate")
    public static final AssetType CERTIFICATE = new AssetType("CERTIFICATE", 4, "certificate");

    @SerializedName("right")
    @SerialName("right")
    public static final AssetType RIGHT = new AssetType("RIGHT", 5, "right");

    private static final /* synthetic */ AssetType[] $values() {
        return new AssetType[]{ETF, MUTUAL_FUND, STOCK, BOND, CERTIFICATE, RIGHT};
    }

    public static EnumEntries<AssetType> getEntries() {
        return $ENTRIES;
    }

    public static AssetType valueOf(String str) {
        return (AssetType) Enum.valueOf(AssetType.class, str);
    }

    public static AssetType[] values() {
        return (AssetType[]) $VALUES.clone();
    }

    /* compiled from: AssetType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/AssetType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) AssetType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<AssetType> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.AssetType", values(), new String[]{"etf", "mutual-fund", InstrumentTradingActivity.PARAM_STOCK_DETAIL, "bond", "certificate", "right"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    private AssetType(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        AssetType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.AssetType$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = AssetType._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }
}
