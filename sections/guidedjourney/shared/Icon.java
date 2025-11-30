package com.moneyfarm.sections.guidedjourney.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.jsonwebtoken.JwsHeader;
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
/* compiled from: Icon.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0087\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Icon;", "", "<init>", "(Ljava/lang/String;I)V", "AnalyticsUp", "ArrowGrowth", "ChartLine", "ChartPieAlt", "Coins", "Compass", "Couple", "Crosshair", "Estate", "Exchange", "Expert", "Gift", "Hourglass", "Kid", "Lock", "MoneyInsert", "MoneyStack", "MoneyWithdrawal", "ShieldCheck", "ShoppingCartAlt", "SlidersVAlt", "Umbrella", "Wallet02", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final class Icon {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Icon[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName("analytics-up")
    @SerialName("analytics-up")
    public static final Icon AnalyticsUp = new Icon("AnalyticsUp", 0);

    @SerializedName("arrow-growth")
    @SerialName("arrow-growth")
    public static final Icon ArrowGrowth = new Icon("ArrowGrowth", 1);

    @SerializedName("chart-line")
    @SerialName("chart-line")
    public static final Icon ChartLine = new Icon("ChartLine", 2);

    @SerializedName("chart-pie-alt")
    @SerialName("chart-pie-alt")
    public static final Icon ChartPieAlt = new Icon("ChartPieAlt", 3);

    @SerializedName("coins")
    @SerialName("coins")
    public static final Icon Coins = new Icon("Coins", 4);

    @SerializedName("compass")
    @SerialName("compass")
    public static final Icon Compass = new Icon("Compass", 5);

    @SerializedName("couple")
    @SerialName("couple")
    public static final Icon Couple = new Icon("Couple", 6);

    @SerializedName("crosshair")
    @SerialName("crosshair")
    public static final Icon Crosshair = new Icon("Crosshair", 7);

    @SerializedName("estate")
    @SerialName("estate")
    public static final Icon Estate = new Icon("Estate", 8);

    @SerializedName("exchange")
    @SerialName("exchange")
    public static final Icon Exchange = new Icon("Exchange", 9);

    @SerializedName("expert")
    @SerialName("expert")
    public static final Icon Expert = new Icon("Expert", 10);

    @SerializedName("gift")
    @SerialName("gift")
    public static final Icon Gift = new Icon("Gift", 11);

    @SerializedName("hourglass")
    @SerialName("hourglass")
    public static final Icon Hourglass = new Icon("Hourglass", 12);

    @SerializedName(JwsHeader.KEY_ID)
    @SerialName(JwsHeader.KEY_ID)
    public static final Icon Kid = new Icon("Kid", 13);

    @SerializedName("lock")
    @SerialName("lock")
    public static final Icon Lock = new Icon("Lock", 14);

    @SerializedName("money-insert")
    @SerialName("money-insert")
    public static final Icon MoneyInsert = new Icon("MoneyInsert", 15);

    @SerializedName("money-stack")
    @SerialName("money-stack")
    public static final Icon MoneyStack = new Icon("MoneyStack", 16);

    @SerializedName("money-withdrawal")
    @SerialName("money-withdrawal")
    public static final Icon MoneyWithdrawal = new Icon("MoneyWithdrawal", 17);

    @SerializedName("shield-check")
    @SerialName("shield-check")
    public static final Icon ShieldCheck = new Icon("ShieldCheck", 18);

    @SerializedName("shopping-cart-alt")
    @SerialName("shopping-cart-alt")
    public static final Icon ShoppingCartAlt = new Icon("ShoppingCartAlt", 19);

    @SerializedName("sliders-v-alt")
    @SerialName("sliders-v-alt")
    public static final Icon SlidersVAlt = new Icon("SlidersVAlt", 20);

    @SerializedName("umbrella")
    @SerialName("umbrella")
    public static final Icon Umbrella = new Icon("Umbrella", 21);

    @SerializedName("wallet-02")
    @SerialName("wallet-02")
    public static final Icon Wallet02 = new Icon("Wallet02", 22);

    private static final /* synthetic */ Icon[] $values() {
        return new Icon[]{AnalyticsUp, ArrowGrowth, ChartLine, ChartPieAlt, Coins, Compass, Couple, Crosshair, Estate, Exchange, Expert, Gift, Hourglass, Kid, Lock, MoneyInsert, MoneyStack, MoneyWithdrawal, ShieldCheck, ShoppingCartAlt, SlidersVAlt, Umbrella, Wallet02};
    }

    public static EnumEntries<Icon> getEntries() {
        return $ENTRIES;
    }

    public static Icon valueOf(String str) {
        return (Icon) Enum.valueOf(Icon.class, str);
    }

    public static Icon[] values() {
        return (Icon[]) $VALUES.clone();
    }

    /* compiled from: Icon.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Icon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/shared/Icon;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) Icon.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Icon> serializer() {
            return get$cachedSerializer();
        }
    }

    private Icon(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.guidedjourney.shared.Icon", values(), new String[]{"analytics-up", "arrow-growth", "chart-line", "chart-pie-alt", "coins", "compass", "couple", "crosshair", "estate", "exchange", "expert", "gift", "hourglass", JwsHeader.KEY_ID, "lock", "money-insert", "money-stack", "money-withdrawal", "shield-check", "shopping-cart-alt", "sliders-v-alt", "umbrella", "wallet-02"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    static {
        Icon[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.shared.Icon$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = Icon._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }
}
