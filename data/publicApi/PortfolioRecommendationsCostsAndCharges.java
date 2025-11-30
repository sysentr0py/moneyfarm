package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0005&'()*B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "", "currency", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Currency;", "costsAndCharges", "", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item;", "<init>", "(Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Currency;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Currency;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCurrency$annotations", "()V", "getCurrency", "()Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Currency;", "getCostsAndCharges$annotations", "getCostsAndCharges", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Currency", "Item", "RequestBody", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsCostsAndCharges {

    @SerializedName("costsAndCharges")
    private final List<Item> costsAndCharges;

    @SerializedName("currency")
    private final Currency currency;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioRecommendationsCostsAndCharges._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PortfolioRecommendationsCostsAndCharges._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges.Currency", Currency.values(), new String[]{"EUR", "GBP"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(PortfolioRecommendationsCostsAndCharges$Item$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioRecommendationsCostsAndCharges copy$default(PortfolioRecommendationsCostsAndCharges portfolioRecommendationsCostsAndCharges, Currency currency, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = portfolioRecommendationsCostsAndCharges.currency;
        }
        if ((i & 2) != 0) {
            list = portfolioRecommendationsCostsAndCharges.costsAndCharges;
        }
        return portfolioRecommendationsCostsAndCharges.copy(currency, list);
    }

    @SerialName("costsAndCharges")
    public static /* synthetic */ void getCostsAndCharges$annotations() {
    }

    @SerialName("currency")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    public final List<Item> component2() {
        return this.costsAndCharges;
    }

    public final PortfolioRecommendationsCostsAndCharges copy(Currency currency, List<Item> costsAndCharges) {
        Intrinsics.checkNotNullParameter(costsAndCharges, "costsAndCharges");
        return new PortfolioRecommendationsCostsAndCharges(currency, costsAndCharges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsCostsAndCharges)) {
            return false;
        }
        PortfolioRecommendationsCostsAndCharges portfolioRecommendationsCostsAndCharges = (PortfolioRecommendationsCostsAndCharges) other;
        return this.currency == portfolioRecommendationsCostsAndCharges.currency && Intrinsics.areEqual(this.costsAndCharges, portfolioRecommendationsCostsAndCharges.costsAndCharges);
    }

    public int hashCode() {
        Currency currency = this.currency;
        return ((currency == null ? 0 : currency.hashCode()) * 31) + this.costsAndCharges.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsCostsAndCharges(currency=" + this.currency + ", costsAndCharges=" + this.costsAndCharges + ")";
    }

    /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioRecommendationsCostsAndCharges> serializer() {
            return PortfolioRecommendationsCostsAndCharges$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioRecommendationsCostsAndCharges(int i, Currency currency, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioRecommendationsCostsAndCharges$$serializer.INSTANCE.getDescriptor());
        }
        this.currency = currency;
        this.costsAndCharges = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioRecommendationsCostsAndCharges self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.currency);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.costsAndCharges);
    }

    public PortfolioRecommendationsCostsAndCharges(Currency currency, List<Item> costsAndCharges) {
        Intrinsics.checkNotNullParameter(costsAndCharges, "costsAndCharges");
        this.currency = currency;
        this.costsAndCharges = costsAndCharges;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final List<Item> getCostsAndCharges() {
        return this.costsAndCharges;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Currency;", "", "<init>", "(Ljava/lang/String;I)V", "EUR", "GBP", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Currency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Currency[] $VALUES;

        @SerializedName("EUR")
        @SerialName("EUR")
        public static final Currency EUR = new Currency("EUR", 0);

        @SerializedName("GBP")
        @SerialName("GBP")
        public static final Currency GBP = new Currency("GBP", 1);

        private static final /* synthetic */ Currency[] $values() {
            return new Currency[]{EUR, GBP};
        }

        public static EnumEntries<Currency> getEntries() {
            return $ENTRIES;
        }

        public static Currency valueOf(String str) {
            return (Currency) Enum.valueOf(Currency.class, str);
        }

        public static Currency[] values() {
            return (Currency[]) $VALUES.clone();
        }

        private Currency(String str, int i) {
        }

        static {
            Currency[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u000489:;B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003JI\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000fHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J%\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\b7R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!R\u001c\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010!¨\u0006<"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item;", "", "modelPortfolioId", "", TypedValues.CycleType.S_WAVE_PERIOD, "category", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Category;", "subCategory", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$SubCategory;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "percentage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Category;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$SubCategory;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Category;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$SubCategory;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelPortfolioId$annotations", "()V", "getModelPortfolioId", "()Ljava/lang/String;", "getPeriod$annotations", "getPeriod", "getCategory$annotations", "getCategory", "()Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Category;", "getSubCategory$annotations", "getSubCategory", "()Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$SubCategory;", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getPercentage$annotations", "getPercentage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Category", "SubCategory", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Item {

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final BigDecimal amount;

        @SerializedName("category")
        private final Category category;

        @SerializedName("modelPortfolioId")
        private final String modelPortfolioId;

        @SerializedName("percentage")
        private final BigDecimal percentage;

        @SerializedName(TypedValues.CycleType.S_WAVE_PERIOD)
        private final String period;

        @SerializedName("subCategory")
        private final SubCategory subCategory;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$Item$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioRecommendationsCostsAndCharges.Item._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$Item$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = PortfolioRecommendationsCostsAndCharges.Item._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$Item$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = PortfolioRecommendationsCostsAndCharges.Item._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$Item$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = PortfolioRecommendationsCostsAndCharges.Item._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges.Item.Category", Category.values(), new String[]{NotificationCompat.CATEGORY_SERVICE, "product"}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges.Item.SubCategory", SubCategory.values(), new String[]{"global-custody", "ongoing-charge", "transaction-cost", "wealth-platform"}, new Annotation[][]{null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, Category category, SubCategory subCategory, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.modelPortfolioId;
            }
            if ((i & 2) != 0) {
                str2 = item.period;
            }
            if ((i & 4) != 0) {
                category = item.category;
            }
            if ((i & 8) != 0) {
                subCategory = item.subCategory;
            }
            if ((i & 16) != 0) {
                bigDecimal = item.amount;
            }
            if ((i & 32) != 0) {
                bigDecimal2 = item.percentage;
            }
            BigDecimal bigDecimal3 = bigDecimal;
            BigDecimal bigDecimal4 = bigDecimal2;
            return item.copy(str, str2, category, subCategory, bigDecimal3, bigDecimal4);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        @SerialName("category")
        public static /* synthetic */ void getCategory$annotations() {
        }

        @SerialName("modelPortfolioId")
        public static /* synthetic */ void getModelPortfolioId$annotations() {
        }

        @SerialName("percentage")
        public static /* synthetic */ void getPercentage$annotations() {
        }

        @SerialName(TypedValues.CycleType.S_WAVE_PERIOD)
        public static /* synthetic */ void getPeriod$annotations() {
        }

        @SerialName("subCategory")
        public static /* synthetic */ void getSubCategory$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPeriod() {
            return this.period;
        }

        /* renamed from: component3, reason: from getter */
        public final Category getCategory() {
            return this.category;
        }

        /* renamed from: component4, reason: from getter */
        public final SubCategory getSubCategory() {
            return this.subCategory;
        }

        /* renamed from: component5, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getPercentage() {
            return this.percentage;
        }

        public final Item copy(String modelPortfolioId, String period, Category category, SubCategory subCategory, BigDecimal amount, BigDecimal percentage) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(period, "period");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            return new Item(modelPortfolioId, period, category, subCategory, amount, percentage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.modelPortfolioId, item.modelPortfolioId) && Intrinsics.areEqual(this.period, item.period) && this.category == item.category && this.subCategory == item.subCategory && Intrinsics.areEqual(this.amount, item.amount) && Intrinsics.areEqual(this.percentage, item.percentage);
        }

        public int hashCode() {
            int hashCode = ((this.modelPortfolioId.hashCode() * 31) + this.period.hashCode()) * 31;
            Category category = this.category;
            int hashCode2 = (hashCode + (category == null ? 0 : category.hashCode())) * 31;
            SubCategory subCategory = this.subCategory;
            return ((((hashCode2 + (subCategory != null ? subCategory.hashCode() : 0)) * 31) + this.amount.hashCode()) * 31) + this.percentage.hashCode();
        }

        public String toString() {
            return "Item(modelPortfolioId=" + this.modelPortfolioId + ", period=" + this.period + ", category=" + this.category + ", subCategory=" + this.subCategory + ", amount=" + this.amount + ", percentage=" + this.percentage + ")";
        }

        /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Item> serializer() {
                return PortfolioRecommendationsCostsAndCharges$Item$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Item(int i, String str, String str2, Category category, SubCategory subCategory, BigDecimal bigDecimal, BigDecimal bigDecimal2, SerializationConstructorMarker serializationConstructorMarker) {
            if (63 != (i & 63)) {
                PluginExceptionsKt.throwMissingFieldException(i, 63, PortfolioRecommendationsCostsAndCharges$Item$$serializer.INSTANCE.getDescriptor());
            }
            this.modelPortfolioId = str;
            this.period = str2;
            this.category = category;
            this.subCategory = subCategory;
            this.amount = bigDecimal;
            this.percentage = bigDecimal2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Item self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.modelPortfolioId);
            output.encodeStringElement(serialDesc, 1, self.period);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.category);
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.subCategory);
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.amount);
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.percentage);
        }

        public Item(String modelPortfolioId, String period, Category category, SubCategory subCategory, BigDecimal amount, BigDecimal percentage) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(period, "period");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(percentage, "percentage");
            this.modelPortfolioId = modelPortfolioId;
            this.period = period;
            this.category = category;
            this.subCategory = subCategory;
            this.amount = amount;
            this.percentage = percentage;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final String getPeriod() {
            return this.period;
        }

        public final Category getCategory() {
            return this.category;
        }

        public final SubCategory getSubCategory() {
            return this.subCategory;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final BigDecimal getPercentage() {
            return this.percentage;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$Category;", "", "<init>", "(Ljava/lang/String;I)V", "Service", "Product", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Category {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Category[] $VALUES;

            @SerializedName(NotificationCompat.CATEGORY_SERVICE)
            @SerialName(NotificationCompat.CATEGORY_SERVICE)
            public static final Category Service = new Category("Service", 0);

            @SerializedName("product")
            @SerialName("product")
            public static final Category Product = new Category("Product", 1);

            private static final /* synthetic */ Category[] $values() {
                return new Category[]{Service, Product};
            }

            public static EnumEntries<Category> getEntries() {
                return $ENTRIES;
            }

            public static Category valueOf(String str) {
                return (Category) Enum.valueOf(Category.class, str);
            }

            public static Category[] values() {
                return (Category[]) $VALUES.clone();
            }

            private Category(String str, int i) {
            }

            static {
                Category[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$Item$SubCategory;", "", "<init>", "(Ljava/lang/String;I)V", "GlobalCustody", "OngoingCharge", "TransactionCost", "WealthPlatform", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class SubCategory {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ SubCategory[] $VALUES;

            @SerializedName("global-custody")
            @SerialName("global-custody")
            public static final SubCategory GlobalCustody = new SubCategory("GlobalCustody", 0);

            @SerializedName("ongoing-charge")
            @SerialName("ongoing-charge")
            public static final SubCategory OngoingCharge = new SubCategory("OngoingCharge", 1);

            @SerializedName("transaction-cost")
            @SerialName("transaction-cost")
            public static final SubCategory TransactionCost = new SubCategory("TransactionCost", 2);

            @SerializedName("wealth-platform")
            @SerialName("wealth-platform")
            public static final SubCategory WealthPlatform = new SubCategory("WealthPlatform", 3);

            private static final /* synthetic */ SubCategory[] $values() {
                return new SubCategory[]{GlobalCustody, OngoingCharge, TransactionCost, WealthPlatform};
            }

            public static EnumEntries<SubCategory> getEntries() {
                return $ENTRIES;
            }

            public static SubCategory valueOf(String str) {
                return (SubCategory) Enum.valueOf(SubCategory.class, str);
            }

            public static SubCategory[] values() {
                return (SubCategory[]) $VALUES.clone();
            }

            private SubCategory(String str, int i) {
            }

            static {
                SubCategory[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006%"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$RequestBody;", "", "periods", "", "", "modelPortfolioIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPeriods$annotations", "()V", "getPeriods", "()Ljava/util/List;", "getModelPortfolioIds$annotations", "getModelPortfolioIds", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class RequestBody {

        @SerializedName("modelPortfolioIds")
        private final List<String> modelPortfolioIds;

        @SerializedName("periods")
        private final List<String> periods;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$RequestBody$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioRecommendationsCostsAndCharges.RequestBody._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges$RequestBody$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = PortfolioRecommendationsCostsAndCharges.RequestBody._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = requestBody.periods;
            }
            if ((i & 2) != 0) {
                list2 = requestBody.modelPortfolioIds;
            }
            return requestBody.copy(list, list2);
        }

        @SerialName("modelPortfolioIds")
        public static /* synthetic */ void getModelPortfolioIds$annotations() {
        }

        @SerialName("periods")
        public static /* synthetic */ void getPeriods$annotations() {
        }

        public final List<String> component1() {
            return this.periods;
        }

        public final List<String> component2() {
            return this.modelPortfolioIds;
        }

        public final RequestBody copy(List<String> periods, List<String> modelPortfolioIds) {
            Intrinsics.checkNotNullParameter(periods, "periods");
            Intrinsics.checkNotNullParameter(modelPortfolioIds, "modelPortfolioIds");
            return new RequestBody(periods, modelPortfolioIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.periods, requestBody.periods) && Intrinsics.areEqual(this.modelPortfolioIds, requestBody.modelPortfolioIds);
        }

        public int hashCode() {
            return (this.periods.hashCode() * 31) + this.modelPortfolioIds.hashCode();
        }

        public String toString() {
            return "RequestBody(periods=" + this.periods + ", modelPortfolioIds=" + this.modelPortfolioIds + ")";
        }

        /* compiled from: PortfolioRecommendationsCostsAndCharges.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$RequestBody$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$RequestBody;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<RequestBody> serializer() {
                return PortfolioRecommendationsCostsAndCharges$RequestBody$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RequestBody(int i, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioRecommendationsCostsAndCharges$RequestBody$$serializer.INSTANCE.getDescriptor());
            }
            this.periods = list;
            this.modelPortfolioIds = list2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(RequestBody self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.periods);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.modelPortfolioIds);
        }

        public RequestBody(List<String> periods, List<String> modelPortfolioIds) {
            Intrinsics.checkNotNullParameter(periods, "periods");
            Intrinsics.checkNotNullParameter(modelPortfolioIds, "modelPortfolioIds");
            this.periods = periods;
            this.modelPortfolioIds = modelPortfolioIds;
        }

        public final List<String> getPeriods() {
            return this.periods;
        }

        public final List<String> getModelPortfolioIds() {
            return this.modelPortfolioIds;
        }
    }
}
