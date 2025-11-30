package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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

/* compiled from: Portfolio.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u0000 r2\u00020\u0001:\nijklmnopqrB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dBÅ\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001c\u0010\"J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\nHÆ\u0003J\t\u0010Q\u001a\u00020\fHÆ\u0003J\t\u0010R\u001a\u00020\fHÆ\u0003J\t\u0010S\u001a\u00020\fHÆ\u0003J\t\u0010T\u001a\u00020\fHÆ\u0003J\t\u0010U\u001a\u00020\fHÆ\u0003J\t\u0010V\u001a\u00020\nHÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u001bHÆ\u0003J»\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\n2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001J\u0013\u0010]\u001a\u00020\b2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\u001fHÖ\u0001J\t\u0010`\u001a\u00020\u0003HÖ\u0001J%\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0002\bhR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010$\u001a\u0004\b-\u0010.R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010$\u001a\u0004\b0\u00101R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010$\u001a\u0004\b3\u00104R\u001c\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010$\u001a\u0004\b6\u00104R\u001c\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010$\u001a\u0004\b8\u00104R\u001c\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u0010$\u001a\u0004\b:\u00104R\u001c\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b;\u0010$\u001a\u0004\b<\u00104R\u001c\u0010\u0011\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010$\u001a\u0004\b>\u00101R\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b?\u0010$\u001a\u0004\b@\u0010AR\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bB\u0010$\u001a\u0004\bC\u0010AR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bD\u0010$\u001a\u0004\bE\u0010FR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bG\u0010$\u001a\u0004\bH\u0010&R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bI\u0010$\u001a\u0004\bJ\u0010K¨\u0006s"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio;", "", "id", "", "name", "account", "Lcom/moneyfarm/data/publicApi/Portfolio$Account;", "canBeClosed", "", "marketValue", "", InvestmentStyleKt.CASH_KEY, "Ljava/math/BigDecimal;", "tradableCash", "reservedCash", "unsettledCash", "withdrawableCash", "netContribution", "assetClasses", "", "Lcom/moneyfarm/data/publicApi/Portfolio$AssetClass;", "holdings", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding;", "status", "Lcom/moneyfarm/data/publicApi/Portfolio$Status;", "firstInvestmentOn", "metadata", "Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Account;ZLjava/lang/Number;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/Portfolio$Status;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Account;ZLjava/lang/Number;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/Portfolio$Status;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getAccount$annotations", "getAccount", "()Lcom/moneyfarm/data/publicApi/Portfolio$Account;", "getCanBeClosed$annotations", "getCanBeClosed", "()Z", "getMarketValue$annotations", "getMarketValue", "()Ljava/lang/Number;", "getCash$annotations", "getCash", "()Ljava/math/BigDecimal;", "getTradableCash$annotations", "getTradableCash", "getReservedCash$annotations", "getReservedCash", "getUnsettledCash$annotations", "getUnsettledCash", "getWithdrawableCash$annotations", "getWithdrawableCash", "getNetContribution$annotations", "getNetContribution", "getAssetClasses$annotations", "getAssetClasses", "()Ljava/util/List;", "getHoldings$annotations", "getHoldings", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/Portfolio$Status;", "getFirstInvestmentOn$annotations", "getFirstInvestmentOn", "getMetadata$annotations", "getMetadata", "()Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "Suitability", "Account", "Recommendation", "AssetClass", "Component", "Holding", "Metadata", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Portfolio {

    @SerializedName("account")
    private final Account account;

    @SerializedName("assetClasses")
    private final List<AssetClass> assetClasses;

    @SerializedName("canBeClosed")
    private final boolean canBeClosed;

    @SerializedName(InvestmentStyleKt.CASH_KEY)
    private final BigDecimal cash;

    @SerializedName("firstInvestmentOn")
    private final String firstInvestmentOn;

    @SerializedName("holdings")
    private final List<Holding> holdings;

    @SerializedName("id")
    private final String id;

    @SerializedName("marketValue")
    private final Number marketValue;

    @SerializedName("metadata")
    private final Metadata metadata;

    @SerializedName("name")
    private final String name;

    @SerializedName("netContribution")
    private final Number netContribution;

    @SerializedName("reservedCash")
    private final BigDecimal reservedCash;

    @SerializedName("status")
    private final Status status;

    @SerializedName("tradableCash")
    private final BigDecimal tradableCash;

    @SerializedName("unsettledCash")
    private final BigDecimal unsettledCash;

    @SerializedName("withdrawableCash")
    private final BigDecimal withdrawableCash;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Portfolio._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Portfolio._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = Portfolio._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = Portfolio._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = Portfolio._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = Portfolio._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$5;
            _childSerializers$_anonymous_$5 = Portfolio._childSerializers$_anonymous_$5();
            return _childSerializers$_anonymous_$5;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$6;
            _childSerializers$_anonymous_$6 = Portfolio._childSerializers$_anonymous_$6();
            return _childSerializers$_anonymous_$6;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$7;
            _childSerializers$_anonymous_$7 = Portfolio._childSerializers$_anonymous_$7();
            return _childSerializers$_anonymous_$7;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$8;
            _childSerializers$_anonymous_$8 = Portfolio._childSerializers$_anonymous_$8();
            return _childSerializers$_anonymous_$8;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(Portfolio$AssetClass$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ArrayListSerializer(Portfolio$Holding$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Portfolio.Status", Status.values(), new String[]{AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "inactive"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ Portfolio copy$default(Portfolio portfolio, String str, String str2, Account account, boolean z, Number number, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, Number number2, List list, List list2, Status status, String str3, Metadata metadata, int i, Object obj) {
        String str4 = (i & 1) != 0 ? portfolio.id : str;
        return portfolio.copy(str4, (i & 2) != 0 ? portfolio.name : str2, (i & 4) != 0 ? portfolio.account : account, (i & 8) != 0 ? portfolio.canBeClosed : z, (i & 16) != 0 ? portfolio.marketValue : number, (i & 32) != 0 ? portfolio.cash : bigDecimal, (i & 64) != 0 ? portfolio.tradableCash : bigDecimal2, (i & 128) != 0 ? portfolio.reservedCash : bigDecimal3, (i & 256) != 0 ? portfolio.unsettledCash : bigDecimal4, (i & 512) != 0 ? portfolio.withdrawableCash : bigDecimal5, (i & 1024) != 0 ? portfolio.netContribution : number2, (i & 2048) != 0 ? portfolio.assetClasses : list, (i & 4096) != 0 ? portfolio.holdings : list2, (i & 8192) != 0 ? portfolio.status : status, (i & 16384) != 0 ? portfolio.firstInvestmentOn : str3, (i & 32768) != 0 ? portfolio.metadata : metadata);
    }

    @SerialName("account")
    public static /* synthetic */ void getAccount$annotations() {
    }

    @SerialName("assetClasses")
    public static /* synthetic */ void getAssetClasses$annotations() {
    }

    @SerialName("canBeClosed")
    public static /* synthetic */ void getCanBeClosed$annotations() {
    }

    @SerialName(InvestmentStyleKt.CASH_KEY)
    public static /* synthetic */ void getCash$annotations() {
    }

    @SerialName("firstInvestmentOn")
    public static /* synthetic */ void getFirstInvestmentOn$annotations() {
    }

    @SerialName("holdings")
    public static /* synthetic */ void getHoldings$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("marketValue")
    public static /* synthetic */ void getMarketValue$annotations() {
    }

    @SerialName("metadata")
    public static /* synthetic */ void getMetadata$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("netContribution")
    public static /* synthetic */ void getNetContribution$annotations() {
    }

    @SerialName("reservedCash")
    public static /* synthetic */ void getReservedCash$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("tradableCash")
    public static /* synthetic */ void getTradableCash$annotations() {
    }

    @SerialName("unsettledCash")
    public static /* synthetic */ void getUnsettledCash$annotations() {
    }

    @SerialName("withdrawableCash")
    public static /* synthetic */ void getWithdrawableCash$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final BigDecimal getWithdrawableCash() {
        return this.withdrawableCash;
    }

    /* renamed from: component11, reason: from getter */
    public final Number getNetContribution() {
        return this.netContribution;
    }

    public final List<AssetClass> component12() {
        return this.assetClasses;
    }

    public final List<Holding> component13() {
        return this.holdings;
    }

    /* renamed from: component14, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component15, reason: from getter */
    public final String getFirstInvestmentOn() {
        return this.firstInvestmentOn;
    }

    /* renamed from: component16, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCanBeClosed() {
        return this.canBeClosed;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getCash() {
        return this.cash;
    }

    /* renamed from: component7, reason: from getter */
    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getReservedCash() {
        return this.reservedCash;
    }

    /* renamed from: component9, reason: from getter */
    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    public final Portfolio copy(String id, String name, Account account, boolean canBeClosed, Number marketValue, BigDecimal cash, BigDecimal tradableCash, BigDecimal reservedCash, BigDecimal unsettledCash, BigDecimal withdrawableCash, Number netContribution, List<AssetClass> assetClasses, List<Holding> holdings, Status status, String firstInvestmentOn, Metadata metadata) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(reservedCash, "reservedCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(withdrawableCash, "withdrawableCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(holdings, "holdings");
        return new Portfolio(id, name, account, canBeClosed, marketValue, cash, tradableCash, reservedCash, unsettledCash, withdrawableCash, netContribution, assetClasses, holdings, status, firstInvestmentOn, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Portfolio)) {
            return false;
        }
        Portfolio portfolio = (Portfolio) other;
        return Intrinsics.areEqual(this.id, portfolio.id) && Intrinsics.areEqual(this.name, portfolio.name) && Intrinsics.areEqual(this.account, portfolio.account) && this.canBeClosed == portfolio.canBeClosed && Intrinsics.areEqual(this.marketValue, portfolio.marketValue) && Intrinsics.areEqual(this.cash, portfolio.cash) && Intrinsics.areEqual(this.tradableCash, portfolio.tradableCash) && Intrinsics.areEqual(this.reservedCash, portfolio.reservedCash) && Intrinsics.areEqual(this.unsettledCash, portfolio.unsettledCash) && Intrinsics.areEqual(this.withdrawableCash, portfolio.withdrawableCash) && Intrinsics.areEqual(this.netContribution, portfolio.netContribution) && Intrinsics.areEqual(this.assetClasses, portfolio.assetClasses) && Intrinsics.areEqual(this.holdings, portfolio.holdings) && this.status == portfolio.status && Intrinsics.areEqual(this.firstInvestmentOn, portfolio.firstInvestmentOn) && Intrinsics.areEqual(this.metadata, portfolio.metadata);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.account.hashCode()) * 31) + Boolean.hashCode(this.canBeClosed)) * 31) + this.marketValue.hashCode()) * 31) + this.cash.hashCode()) * 31) + this.tradableCash.hashCode()) * 31) + this.reservedCash.hashCode()) * 31) + this.unsettledCash.hashCode()) * 31) + this.withdrawableCash.hashCode()) * 31) + this.netContribution.hashCode()) * 31) + this.assetClasses.hashCode()) * 31) + this.holdings.hashCode()) * 31;
        Status status = this.status;
        int hashCode2 = (hashCode + (status == null ? 0 : status.hashCode())) * 31;
        String str = this.firstInvestmentOn;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Metadata metadata = this.metadata;
        return hashCode3 + (metadata != null ? metadata.hashCode() : 0);
    }

    public String toString() {
        return "Portfolio(id=" + this.id + ", name=" + this.name + ", account=" + this.account + ", canBeClosed=" + this.canBeClosed + ", marketValue=" + this.marketValue + ", cash=" + this.cash + ", tradableCash=" + this.tradableCash + ", reservedCash=" + this.reservedCash + ", unsettledCash=" + this.unsettledCash + ", withdrawableCash=" + this.withdrawableCash + ", netContribution=" + this.netContribution + ", assetClasses=" + this.assetClasses + ", holdings=" + this.holdings + ", status=" + this.status + ", firstInvestmentOn=" + this.firstInvestmentOn + ", metadata=" + this.metadata + ")";
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Portfolio> serializer() {
            return Portfolio$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Portfolio(int i, String str, String str2, Account account, boolean z, Number number, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, Number number2, List list, List list2, Status status, String str3, Metadata metadata, SerializationConstructorMarker serializationConstructorMarker) {
        if (65535 != (i & 65535)) {
            PluginExceptionsKt.throwMissingFieldException(i, 65535, Portfolio$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.account = account;
        this.canBeClosed = z;
        this.marketValue = number;
        this.cash = bigDecimal;
        this.tradableCash = bigDecimal2;
        this.reservedCash = bigDecimal3;
        this.unsettledCash = bigDecimal4;
        this.withdrawableCash = bigDecimal5;
        this.netContribution = number2;
        this.assetClasses = list;
        this.holdings = list2;
        this.status = status;
        this.firstInvestmentOn = str3;
        this.metadata = metadata;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Portfolio self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeSerializableElement(serialDesc, 2, Portfolio$Account$$serializer.INSTANCE, self.account);
        output.encodeBooleanElement(serialDesc, 3, self.canBeClosed);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.marketValue);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.cash);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.tradableCash);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.reservedCash);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.unsettledCash);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.withdrawableCash);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.netContribution);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.assetClasses);
        output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.holdings);
        output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.status);
        output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.firstInvestmentOn);
        output.encodeNullableSerializableElement(serialDesc, 15, Portfolio$Metadata$$serializer.INSTANCE, self.metadata);
    }

    public Portfolio(String id, String name, Account account, boolean z, Number marketValue, BigDecimal cash, BigDecimal tradableCash, BigDecimal reservedCash, BigDecimal unsettledCash, BigDecimal withdrawableCash, Number netContribution, List<AssetClass> assetClasses, List<Holding> holdings, Status status, String str, Metadata metadata) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(reservedCash, "reservedCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(withdrawableCash, "withdrawableCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(holdings, "holdings");
        this.id = id;
        this.name = name;
        this.account = account;
        this.canBeClosed = z;
        this.marketValue = marketValue;
        this.cash = cash;
        this.tradableCash = tradableCash;
        this.reservedCash = reservedCash;
        this.unsettledCash = unsettledCash;
        this.withdrawableCash = withdrawableCash;
        this.netContribution = netContribution;
        this.assetClasses = assetClasses;
        this.holdings = holdings;
        this.status = status;
        this.firstInvestmentOn = str;
        this.metadata = metadata;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final boolean getCanBeClosed() {
        return this.canBeClosed;
    }

    public final Number getMarketValue() {
        return this.marketValue;
    }

    public final BigDecimal getCash() {
        return this.cash;
    }

    public final BigDecimal getTradableCash() {
        return this.tradableCash;
    }

    public final BigDecimal getReservedCash() {
        return this.reservedCash;
    }

    public final BigDecimal getUnsettledCash() {
        return this.unsettledCash;
    }

    public final BigDecimal getWithdrawableCash() {
        return this.withdrawableCash;
    }

    public final Number getNetContribution() {
        return this.netContribution;
    }

    public final List<AssetClass> getAssetClasses() {
        return this.assetClasses;
    }

    public final List<Holding> getHoldings() {
        return this.holdings;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getFirstInvestmentOn() {
        return this.firstInvestmentOn;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Active", "Inactive", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
        @SerialName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
        public static final Status Active = new Status("Active", 0);

        @SerializedName("inactive")
        @SerialName("inactive")
        public static final Status Inactive = new Status("Inactive", 1);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Active, Inactive};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "", "<init>", "(Ljava/lang/String;I)V", "UnsuitableConservative", "SuitableConservative", "SuitableLowerRisk", "SuitableRecommendedRisk", "SuitableHigherRisk", "SuitableAggressive", "UnsuitableAggressive", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Suitability {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Suitability[] $VALUES;

        @SerializedName("unsuitable-conservative")
        @SerialName("unsuitable-conservative")
        public static final Suitability UnsuitableConservative = new Suitability("UnsuitableConservative", 0);

        @SerializedName("suitable-conservative")
        @SerialName("suitable-conservative")
        public static final Suitability SuitableConservative = new Suitability("SuitableConservative", 1);

        @SerializedName("suitable-lower-risk")
        @SerialName("suitable-lower-risk")
        public static final Suitability SuitableLowerRisk = new Suitability("SuitableLowerRisk", 2);

        @SerializedName("suitable-recommended-risk")
        @SerialName("suitable-recommended-risk")
        public static final Suitability SuitableRecommendedRisk = new Suitability("SuitableRecommendedRisk", 3);

        @SerializedName("suitable-higher-risk")
        @SerialName("suitable-higher-risk")
        public static final Suitability SuitableHigherRisk = new Suitability("SuitableHigherRisk", 4);

        @SerializedName("suitable-aggressive")
        @SerialName("suitable-aggressive")
        public static final Suitability SuitableAggressive = new Suitability("SuitableAggressive", 5);

        @SerializedName("unsuitable-aggressive")
        @SerialName("unsuitable-aggressive")
        public static final Suitability UnsuitableAggressive = new Suitability("UnsuitableAggressive", 6);

        private static final /* synthetic */ Suitability[] $values() {
            return new Suitability[]{UnsuitableConservative, SuitableConservative, SuitableLowerRisk, SuitableRecommendedRisk, SuitableHigherRisk, SuitableAggressive, UnsuitableAggressive};
        }

        public static EnumEntries<Suitability> getEntries() {
            return $ENTRIES;
        }

        public static Suitability valueOf(String str) {
            return (Suitability) Enum.valueOf(Suitability.class, str);
        }

        public static Suitability[] values() {
            return (Suitability[]) $VALUES.clone();
        }

        private Suitability(String str, int i) {
        }

        static {
            Suitability[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Account;", "", "id", "", "product", "Lcom/moneyfarm/data/publicApi/AccountProduct;", "currency", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/AccountProduct;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/AccountProduct;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getProduct$annotations", "getProduct", "()Lcom/moneyfarm/data/publicApi/AccountProduct;", "getCurrency$annotations", "getCurrency", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Account {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("currency")
        private final String currency;

        @SerializedName("id")
        private final String id;

        @SerializedName("product")
        private final AccountProduct product;

        public static /* synthetic */ Account copy$default(Account account, String str, AccountProduct accountProduct, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = account.id;
            }
            if ((i & 2) != 0) {
                accountProduct = account.product;
            }
            if ((i & 4) != 0) {
                str2 = account.currency;
            }
            return account.copy(str, accountProduct, str2);
        }

        @SerialName("currency")
        public static /* synthetic */ void getCurrency$annotations() {
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("product")
        public static /* synthetic */ void getProduct$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final AccountProduct getProduct() {
            return this.product;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        public final Account copy(String id, AccountProduct product, String currency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Account(id, product, currency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Account)) {
                return false;
            }
            Account account = (Account) other;
            return Intrinsics.areEqual(this.id, account.id) && Intrinsics.areEqual(this.product, account.product) && Intrinsics.areEqual(this.currency, account.currency);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.product.hashCode()) * 31) + this.currency.hashCode();
        }

        public String toString() {
            return "Account(id=" + this.id + ", product=" + this.product + ", currency=" + this.currency + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Account$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Account;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Account> serializer() {
                return Portfolio$Account$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Account(int i, String str, AccountProduct accountProduct, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, Portfolio$Account$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.product = accountProduct;
            this.currency = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Account self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeSerializableElement(serialDesc, 1, AccountProduct$$serializer.INSTANCE, self.product);
            output.encodeStringElement(serialDesc, 2, self.currency);
        }

        public Account(String id, AccountProduct product, String currency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.id = id;
            this.product = product;
            this.currency = currency;
        }

        public final String getId() {
            return this.id;
        }

        public final AccountProduct getProduct() {
            return this.product;
        }

        public final String getCurrency() {
            return this.currency;
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002CDBU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011Bm\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003Je\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u001cR\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010)R$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010,¨\u0006E"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;", "", "id", "", "timeHorizonYears", "", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "riskLevel", "modelPortfolioId", "suitability", "Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "<init>", "(Ljava/lang/String;ILcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;ILjava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;ILjava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getTimeHorizonYears$annotations", "getTimeHorizonYears", "()I", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getRiskLevel$annotations", "getRiskLevel", "getModelPortfolioId$annotations", "getModelPortfolioId", "getSuitability$annotations", "getSuitability", "()Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "getSatellites$annotations", "getSatellites", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Recommendation {

        @SerializedName("id")
        private final String id;

        @SerializedName("investmentAllocation")
        private final InvestmentAllocation investmentAllocation;

        @SerializedName("investmentStyle")
        private final InvestmentStyle investmentStyle;

        @SerializedName("modelPortfolioId")
        private final String modelPortfolioId;

        @SerializedName("riskLevel")
        private final int riskLevel;

        @SerializedName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
        private final List<String> satellites;

        @SerializedName("suitabilityStatus")
        private final Suitability suitability;

        @SerializedName("timeHorizonYears")
        private final int timeHorizonYears;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Recommendation$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Portfolio.Recommendation._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Recommendation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = Portfolio.Recommendation._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Recommendation$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = Portfolio.Recommendation._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Recommendation$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = Portfolio.Recommendation._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return InvestmentStyle.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentAllocation", InvestmentAllocation.values(), new String[]{InvestmentAllocationKt.FIXED_KEY, InvestmentAllocationKt.MANAGED_KEY, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY}, new Annotation[][]{null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Portfolio.Suitability", Suitability.values(), new String[]{"unsuitable-conservative", "suitable-conservative", "suitable-lower-risk", "suitable-recommended-risk", "suitable-higher-risk", "suitable-aggressive", "unsuitable-aggressive"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        public static /* synthetic */ Recommendation copy$default(Recommendation recommendation, String str, int i, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i2, String str2, Suitability suitability, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = recommendation.id;
            }
            if ((i3 & 2) != 0) {
                i = recommendation.timeHorizonYears;
            }
            if ((i3 & 4) != 0) {
                investmentStyle = recommendation.investmentStyle;
            }
            if ((i3 & 8) != 0) {
                investmentAllocation = recommendation.investmentAllocation;
            }
            if ((i3 & 16) != 0) {
                i2 = recommendation.riskLevel;
            }
            if ((i3 & 32) != 0) {
                str2 = recommendation.modelPortfolioId;
            }
            if ((i3 & 64) != 0) {
                suitability = recommendation.suitability;
            }
            if ((i3 & 128) != 0) {
                list = recommendation.satellites;
            }
            Suitability suitability2 = suitability;
            List list2 = list;
            int i4 = i2;
            String str3 = str2;
            return recommendation.copy(str, i, investmentStyle, investmentAllocation, i4, str3, suitability2, list2);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("investmentAllocation")
        public static /* synthetic */ void getInvestmentAllocation$annotations() {
        }

        @SerialName("investmentStyle")
        public static /* synthetic */ void getInvestmentStyle$annotations() {
        }

        @SerialName("modelPortfolioId")
        public static /* synthetic */ void getModelPortfolioId$annotations() {
        }

        @SerialName("riskLevel")
        public static /* synthetic */ void getRiskLevel$annotations() {
        }

        @SerialName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
        public static /* synthetic */ void getSatellites$annotations() {
        }

        @SerialName("suitabilityStatus")
        public static /* synthetic */ void getSuitability$annotations() {
        }

        @SerialName("timeHorizonYears")
        public static /* synthetic */ void getTimeHorizonYears$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocation getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        /* renamed from: component5, reason: from getter */
        public final int getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component6, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component7, reason: from getter */
        public final Suitability getSuitability() {
            return this.suitability;
        }

        public final List<String> component8() {
            return this.satellites;
        }

        public final Recommendation copy(String id, int timeHorizonYears, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int riskLevel, String modelPortfolioId, Suitability suitability, List<String> satellites) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(suitability, "suitability");
            return new Recommendation(id, timeHorizonYears, investmentStyle, investmentAllocation, riskLevel, modelPortfolioId, suitability, satellites);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recommendation)) {
                return false;
            }
            Recommendation recommendation = (Recommendation) other;
            return Intrinsics.areEqual(this.id, recommendation.id) && this.timeHorizonYears == recommendation.timeHorizonYears && this.investmentStyle == recommendation.investmentStyle && this.investmentAllocation == recommendation.investmentAllocation && this.riskLevel == recommendation.riskLevel && Intrinsics.areEqual(this.modelPortfolioId, recommendation.modelPortfolioId) && this.suitability == recommendation.suitability && Intrinsics.areEqual(this.satellites, recommendation.satellites);
        }

        public int hashCode() {
            int hashCode = ((this.id.hashCode() * 31) + Integer.hashCode(this.timeHorizonYears)) * 31;
            InvestmentStyle investmentStyle = this.investmentStyle;
            int hashCode2 = (hashCode + (investmentStyle == null ? 0 : investmentStyle.hashCode())) * 31;
            InvestmentAllocation investmentAllocation = this.investmentAllocation;
            int hashCode3 = (((((((hashCode2 + (investmentAllocation == null ? 0 : investmentAllocation.hashCode())) * 31) + Integer.hashCode(this.riskLevel)) * 31) + this.modelPortfolioId.hashCode()) * 31) + this.suitability.hashCode()) * 31;
            List<String> list = this.satellites;
            return hashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Recommendation(id=" + this.id + ", timeHorizonYears=" + this.timeHorizonYears + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", riskLevel=" + this.riskLevel + ", modelPortfolioId=" + this.modelPortfolioId + ", suitability=" + this.suitability + ", satellites=" + this.satellites + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Recommendation> serializer() {
                return Portfolio$Recommendation$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Recommendation(int i, String str, int i2, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i3, String str2, Suitability suitability, List list, SerializationConstructorMarker serializationConstructorMarker) {
            if (127 != (i & 127)) {
                PluginExceptionsKt.throwMissingFieldException(i, 127, Portfolio$Recommendation$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.timeHorizonYears = i2;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.riskLevel = i3;
            this.modelPortfolioId = str2;
            this.suitability = suitability;
            if ((i & 128) == 0) {
                this.satellites = null;
            } else {
                this.satellites = list;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Recommendation self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeIntElement(serialDesc, 1, self.timeHorizonYears);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.investmentStyle);
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.investmentAllocation);
            output.encodeIntElement(serialDesc, 4, self.riskLevel);
            output.encodeStringElement(serialDesc, 5, self.modelPortfolioId);
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.suitability);
            if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.satellites == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.satellites);
        }

        public Recommendation(String id, int i, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i2, String modelPortfolioId, Suitability suitability, List<String> list) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(suitability, "suitability");
            this.id = id;
            this.timeHorizonYears = i;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.riskLevel = i2;
            this.modelPortfolioId = modelPortfolioId;
            this.suitability = suitability;
            this.satellites = list;
        }

        public /* synthetic */ Recommendation(String str, int i, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i2, String str2, Suitability suitability, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, investmentStyle, investmentAllocation, i2, str2, suitability, (i3 & 128) != 0 ? null : list);
        }

        public final String getId() {
            return this.id;
        }

        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocation getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final int getRiskLevel() {
            return this.riskLevel;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final Suitability getSuitability() {
            return this.suitability;
        }

        public final List<String> getSatellites() {
            return this.satellites;
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$AssetClass;", "", "id", "", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getWeight$annotations", "getWeight", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AssetClass {

        @SerializedName("id")
        private final String id;

        @SerializedName("weight")
        private final Number weight;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$AssetClass$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Portfolio.AssetClass._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ AssetClass copy$default(AssetClass assetClass, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assetClass.id;
            }
            if ((i & 2) != 0) {
                number = assetClass.weight;
            }
            return assetClass.copy(str, number);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getWeight() {
            return this.weight;
        }

        public final AssetClass copy(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            return new AssetClass(id, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssetClass)) {
                return false;
            }
            AssetClass assetClass = (AssetClass) other;
            return Intrinsics.areEqual(this.id, assetClass.id) && Intrinsics.areEqual(this.weight, assetClass.weight);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.weight.hashCode();
        }

        public String toString() {
            return "AssetClass(id=" + this.id + ", weight=" + this.weight + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$AssetClass$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$AssetClass;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AssetClass> serializer() {
                return Portfolio$AssetClass$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AssetClass(int i, String str, Number number, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, Portfolio$AssetClass$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.weight = number;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(AssetClass self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.weight);
        }

        public AssetClass(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            this.id = id;
            this.weight = weight;
        }

        public final String getId() {
            return this.id;
        }

        public final Number getWeight() {
            return this.weight;
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Component;", "", "id", "", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getWeight$annotations", "getWeight", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Component {

        @SerializedName("id")
        private final String id;

        @SerializedName("weight")
        private final Number weight;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Component$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Portfolio.Component._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Component copy$default(Component component, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = component.id;
            }
            if ((i & 2) != 0) {
                number = component.weight;
            }
            return component.copy(str, number);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getWeight() {
            return this.weight;
        }

        public final Component copy(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            return new Component(id, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return Intrinsics.areEqual(this.id, component.id) && Intrinsics.areEqual(this.weight, component.weight);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.weight.hashCode();
        }

        public String toString() {
            return "Component(id=" + this.id + ", weight=" + this.weight + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Component$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Component;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Component> serializer() {
                return Portfolio$Component$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Component(int i, String str, Number number, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, Portfolio$Component$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.weight = number;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Component self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.weight);
        }

        public Component(String id, Number weight) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(weight, "weight");
            this.id = id;
            this.weight = weight;
        }

        public final String getId() {
            return this.id;
        }

        public final Number getWeight() {
            return this.weight;
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0003RSTBu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0091\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0015HÖ\u0001J\t\u0010I\u001a\u00020\u000fHÖ\u0001J%\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020PH\u0001¢\u0006\u0002\bQR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001fR\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001fR\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001fR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001fR\u001c\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001fR\u001c\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001fR\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u001fR\u001c\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001fR\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u001a\u001a\u0004\b1\u00102R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u001fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010\u001a\u001a\u0004\b6\u0010\u001f¨\u0006U"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Holding;", "", "instrument", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;", "quantity", "", "tradableQuantity", "price", "marketValue", "volumeWeightedAveragePriceGross", "volumeWeightedAveragePriceNet", "performanceGross", "performanceNet", "profitOrLossGross", "currency", "", "accruedInterest", "averageFxRate", "<init>", "(Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrument$annotations", "()V", "getInstrument", "()Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;", "getQuantity$annotations", "getQuantity", "()Ljava/lang/Number;", "getTradableQuantity$annotations", "getTradableQuantity", "getPrice$annotations", "getPrice", "getMarketValue$annotations", "getMarketValue", "getVolumeWeightedAveragePriceGross$annotations", "getVolumeWeightedAveragePriceGross", "getVolumeWeightedAveragePriceNet$annotations", "getVolumeWeightedAveragePriceNet", "getPerformanceGross$annotations", "getPerformanceGross", "getPerformanceNet$annotations", "getPerformanceNet", "getProfitOrLossGross$annotations", "getProfitOrLossGross", "getCurrency$annotations", "getCurrency", "()Ljava/lang/String;", "getAccruedInterest$annotations", "getAccruedInterest", "getAverageFxRate$annotations", "getAverageFxRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Instrument", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Holding {

        @SerializedName("accruedInterest")
        private final Number accruedInterest;

        @SerializedName("averageFxRate")
        private final Number averageFxRate;

        @SerializedName("currency")
        private final String currency;

        @SerializedName("instrument")
        private final Instrument instrument;

        @SerializedName("marketValue")
        private final Number marketValue;

        @SerializedName("performanceGross")
        private final Number performanceGross;

        @SerializedName("performanceNet")
        private final Number performanceNet;

        @SerializedName("price")
        private final Number price;

        @SerializedName("profitOrLossGross")
        private final Number profitOrLossGross;

        @SerializedName("quantity")
        private final Number quantity;

        @SerializedName("tradableQuantity")
        private final Number tradableQuantity;

        @SerializedName("volumeWeightedAveragePriceGross")
        private final Number volumeWeightedAveragePriceGross;

        @SerializedName("volumeWeightedAveragePriceNet")
        private final Number volumeWeightedAveragePriceNet;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Portfolio.Holding._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = Portfolio.Holding._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = Portfolio.Holding._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = Portfolio.Holding._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$3;
                _childSerializers$_anonymous_$3 = Portfolio.Holding._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$4;
                _childSerializers$_anonymous_$4 = Portfolio.Holding._childSerializers$_anonymous_$4();
                return _childSerializers$_anonymous_$4;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$5;
                _childSerializers$_anonymous_$5 = Portfolio.Holding._childSerializers$_anonymous_$5();
                return _childSerializers$_anonymous_$5;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$6;
                _childSerializers$_anonymous_$6 = Portfolio.Holding._childSerializers$_anonymous_$6();
                return _childSerializers$_anonymous_$6;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$7;
                _childSerializers$_anonymous_$7 = Portfolio.Holding._childSerializers$_anonymous_$7();
                return _childSerializers$_anonymous_$7;
            }
        }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$8;
                _childSerializers$_anonymous_$8 = Portfolio.Holding._childSerializers$_anonymous_$8();
                return _childSerializers$_anonymous_$8;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$9;
                _childSerializers$_anonymous_$9 = Portfolio.Holding._childSerializers$_anonymous_$9();
                return _childSerializers$_anonymous_$9;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$9() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Holding copy$default(Holding holding, Instrument instrument, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, String str, Number number10, Number number11, int i, Object obj) {
            if ((i & 1) != 0) {
                instrument = holding.instrument;
            }
            return holding.copy(instrument, (i & 2) != 0 ? holding.quantity : number, (i & 4) != 0 ? holding.tradableQuantity : number2, (i & 8) != 0 ? holding.price : number3, (i & 16) != 0 ? holding.marketValue : number4, (i & 32) != 0 ? holding.volumeWeightedAveragePriceGross : number5, (i & 64) != 0 ? holding.volumeWeightedAveragePriceNet : number6, (i & 128) != 0 ? holding.performanceGross : number7, (i & 256) != 0 ? holding.performanceNet : number8, (i & 512) != 0 ? holding.profitOrLossGross : number9, (i & 1024) != 0 ? holding.currency : str, (i & 2048) != 0 ? holding.accruedInterest : number10, (i & 4096) != 0 ? holding.averageFxRate : number11);
        }

        @SerialName("accruedInterest")
        public static /* synthetic */ void getAccruedInterest$annotations() {
        }

        @SerialName("averageFxRate")
        public static /* synthetic */ void getAverageFxRate$annotations() {
        }

        @SerialName("currency")
        public static /* synthetic */ void getCurrency$annotations() {
        }

        @SerialName("instrument")
        public static /* synthetic */ void getInstrument$annotations() {
        }

        @SerialName("marketValue")
        public static /* synthetic */ void getMarketValue$annotations() {
        }

        @SerialName("performanceGross")
        public static /* synthetic */ void getPerformanceGross$annotations() {
        }

        @SerialName("performanceNet")
        public static /* synthetic */ void getPerformanceNet$annotations() {
        }

        @SerialName("price")
        public static /* synthetic */ void getPrice$annotations() {
        }

        @SerialName("profitOrLossGross")
        public static /* synthetic */ void getProfitOrLossGross$annotations() {
        }

        @SerialName("quantity")
        public static /* synthetic */ void getQuantity$annotations() {
        }

        @SerialName("tradableQuantity")
        public static /* synthetic */ void getTradableQuantity$annotations() {
        }

        @SerialName("volumeWeightedAveragePriceGross")
        public static /* synthetic */ void getVolumeWeightedAveragePriceGross$annotations() {
        }

        @SerialName("volumeWeightedAveragePriceNet")
        public static /* synthetic */ void getVolumeWeightedAveragePriceNet$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Instrument getInstrument() {
            return this.instrument;
        }

        /* renamed from: component10, reason: from getter */
        public final Number getProfitOrLossGross() {
            return this.profitOrLossGross;
        }

        /* renamed from: component11, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* renamed from: component12, reason: from getter */
        public final Number getAccruedInterest() {
            return this.accruedInterest;
        }

        /* renamed from: component13, reason: from getter */
        public final Number getAverageFxRate() {
            return this.averageFxRate;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getQuantity() {
            return this.quantity;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getTradableQuantity() {
            return this.tradableQuantity;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getPrice() {
            return this.price;
        }

        /* renamed from: component5, reason: from getter */
        public final Number getMarketValue() {
            return this.marketValue;
        }

        /* renamed from: component6, reason: from getter */
        public final Number getVolumeWeightedAveragePriceGross() {
            return this.volumeWeightedAveragePriceGross;
        }

        /* renamed from: component7, reason: from getter */
        public final Number getVolumeWeightedAveragePriceNet() {
            return this.volumeWeightedAveragePriceNet;
        }

        /* renamed from: component8, reason: from getter */
        public final Number getPerformanceGross() {
            return this.performanceGross;
        }

        /* renamed from: component9, reason: from getter */
        public final Number getPerformanceNet() {
            return this.performanceNet;
        }

        public final Holding copy(Instrument instrument, Number quantity, Number tradableQuantity, Number price, Number marketValue, Number volumeWeightedAveragePriceGross, Number volumeWeightedAveragePriceNet, Number performanceGross, Number performanceNet, Number profitOrLossGross, String currency, Number accruedInterest, Number averageFxRate) {
            Intrinsics.checkNotNullParameter(instrument, "instrument");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceGross, "volumeWeightedAveragePriceGross");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceNet, "volumeWeightedAveragePriceNet");
            Intrinsics.checkNotNullParameter(performanceGross, "performanceGross");
            Intrinsics.checkNotNullParameter(performanceNet, "performanceNet");
            Intrinsics.checkNotNullParameter(profitOrLossGross, "profitOrLossGross");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Holding(instrument, quantity, tradableQuantity, price, marketValue, volumeWeightedAveragePriceGross, volumeWeightedAveragePriceNet, performanceGross, performanceNet, profitOrLossGross, currency, accruedInterest, averageFxRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Holding)) {
                return false;
            }
            Holding holding = (Holding) other;
            return Intrinsics.areEqual(this.instrument, holding.instrument) && Intrinsics.areEqual(this.quantity, holding.quantity) && Intrinsics.areEqual(this.tradableQuantity, holding.tradableQuantity) && Intrinsics.areEqual(this.price, holding.price) && Intrinsics.areEqual(this.marketValue, holding.marketValue) && Intrinsics.areEqual(this.volumeWeightedAveragePriceGross, holding.volumeWeightedAveragePriceGross) && Intrinsics.areEqual(this.volumeWeightedAveragePriceNet, holding.volumeWeightedAveragePriceNet) && Intrinsics.areEqual(this.performanceGross, holding.performanceGross) && Intrinsics.areEqual(this.performanceNet, holding.performanceNet) && Intrinsics.areEqual(this.profitOrLossGross, holding.profitOrLossGross) && Intrinsics.areEqual(this.currency, holding.currency) && Intrinsics.areEqual(this.accruedInterest, holding.accruedInterest) && Intrinsics.areEqual(this.averageFxRate, holding.averageFxRate);
        }

        public int hashCode() {
            int hashCode = ((this.instrument.hashCode() * 31) + this.quantity.hashCode()) * 31;
            Number number = this.tradableQuantity;
            int hashCode2 = (((((((((((((((((hashCode + (number == null ? 0 : number.hashCode())) * 31) + this.price.hashCode()) * 31) + this.marketValue.hashCode()) * 31) + this.volumeWeightedAveragePriceGross.hashCode()) * 31) + this.volumeWeightedAveragePriceNet.hashCode()) * 31) + this.performanceGross.hashCode()) * 31) + this.performanceNet.hashCode()) * 31) + this.profitOrLossGross.hashCode()) * 31) + this.currency.hashCode()) * 31;
            Number number2 = this.accruedInterest;
            int hashCode3 = (hashCode2 + (number2 == null ? 0 : number2.hashCode())) * 31;
            Number number3 = this.averageFxRate;
            return hashCode3 + (number3 != null ? number3.hashCode() : 0);
        }

        public String toString() {
            return "Holding(instrument=" + this.instrument + ", quantity=" + this.quantity + ", tradableQuantity=" + this.tradableQuantity + ", price=" + this.price + ", marketValue=" + this.marketValue + ", volumeWeightedAveragePriceGross=" + this.volumeWeightedAveragePriceGross + ", volumeWeightedAveragePriceNet=" + this.volumeWeightedAveragePriceNet + ", performanceGross=" + this.performanceGross + ", performanceNet=" + this.performanceNet + ", profitOrLossGross=" + this.profitOrLossGross + ", currency=" + this.currency + ", accruedInterest=" + this.accruedInterest + ", averageFxRate=" + this.averageFxRate + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Holding> serializer() {
                return Portfolio$Holding$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Holding(int i, Instrument instrument, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, String str, Number number10, Number number11, SerializationConstructorMarker serializationConstructorMarker) {
            if (8191 != (i & 8191)) {
                PluginExceptionsKt.throwMissingFieldException(i, 8191, Portfolio$Holding$$serializer.INSTANCE.getDescriptor());
            }
            this.instrument = instrument;
            this.quantity = number;
            this.tradableQuantity = number2;
            this.price = number3;
            this.marketValue = number4;
            this.volumeWeightedAveragePriceGross = number5;
            this.volumeWeightedAveragePriceNet = number6;
            this.performanceGross = number7;
            this.performanceNet = number8;
            this.profitOrLossGross = number9;
            this.currency = str;
            this.accruedInterest = number10;
            this.averageFxRate = number11;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Holding self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, Portfolio$Holding$Instrument$$serializer.INSTANCE, self.instrument);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.quantity);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.tradableQuantity);
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.price);
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.marketValue);
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.volumeWeightedAveragePriceGross);
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.volumeWeightedAveragePriceNet);
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.performanceGross);
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.performanceNet);
            output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.profitOrLossGross);
            output.encodeStringElement(serialDesc, 10, self.currency);
            output.encodeNullableSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.accruedInterest);
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.averageFxRate);
        }

        public Holding(Instrument instrument, Number quantity, Number number, Number price, Number marketValue, Number volumeWeightedAveragePriceGross, Number volumeWeightedAveragePriceNet, Number performanceGross, Number performanceNet, Number profitOrLossGross, String currency, Number number2, Number number3) {
            Intrinsics.checkNotNullParameter(instrument, "instrument");
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(marketValue, "marketValue");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceGross, "volumeWeightedAveragePriceGross");
            Intrinsics.checkNotNullParameter(volumeWeightedAveragePriceNet, "volumeWeightedAveragePriceNet");
            Intrinsics.checkNotNullParameter(performanceGross, "performanceGross");
            Intrinsics.checkNotNullParameter(performanceNet, "performanceNet");
            Intrinsics.checkNotNullParameter(profitOrLossGross, "profitOrLossGross");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.instrument = instrument;
            this.quantity = quantity;
            this.tradableQuantity = number;
            this.price = price;
            this.marketValue = marketValue;
            this.volumeWeightedAveragePriceGross = volumeWeightedAveragePriceGross;
            this.volumeWeightedAveragePriceNet = volumeWeightedAveragePriceNet;
            this.performanceGross = performanceGross;
            this.performanceNet = performanceNet;
            this.profitOrLossGross = profitOrLossGross;
            this.currency = currency;
            this.accruedInterest = number2;
            this.averageFxRate = number3;
        }

        public final Instrument getInstrument() {
            return this.instrument;
        }

        public final Number getQuantity() {
            return this.quantity;
        }

        public final Number getTradableQuantity() {
            return this.tradableQuantity;
        }

        public final Number getPrice() {
            return this.price;
        }

        public final Number getMarketValue() {
            return this.marketValue;
        }

        public final Number getVolumeWeightedAveragePriceGross() {
            return this.volumeWeightedAveragePriceGross;
        }

        public final Number getVolumeWeightedAveragePriceNet() {
            return this.volumeWeightedAveragePriceNet;
        }

        public final Number getPerformanceGross() {
            return this.performanceGross;
        }

        public final Number getPerformanceNet() {
            return this.performanceNet;
        }

        public final Number getProfitOrLossGross() {
            return this.profitOrLossGross;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final Number getAccruedInterest() {
            return this.accruedInterest;
        }

        public final Number getAverageFxRate() {
            return this.averageFxRate;
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBk\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u000fHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001e\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010#R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0016¨\u0006>"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;", "", "id", "", "name", "displayName", "isin", "assetClassId", "logo", "assetType", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getDisplayName$annotations", "getDisplayName", "getIsin$annotations", "getIsin", "getAssetClassId$annotations", "getAssetClassId", "getLogo$annotations", "getLogo", "getAssetType$annotations", "getAssetType", "()Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "getCurrency$annotations", "getCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Instrument {

            @SerializedName("assetClassId")
            private final String assetClassId;

            @SerializedName("assetType")
            private final AssetType assetType;

            @SerializedName("currency")
            private final String currency;

            @SerializedName("displayName")
            private final String displayName;

            @SerializedName("id")
            private final String id;

            @SerializedName("isin")
            private final String isin;

            @SerializedName("logo")
            private final String logo;

            @SerializedName("name")
            private final String name;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Holding$Instrument$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = Portfolio.Holding.Instrument._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), null};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return AssetType.INSTANCE.serializer();
            }

            public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, String str3, String str4, String str5, String str6, AssetType assetType, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = instrument.id;
                }
                if ((i & 2) != 0) {
                    str2 = instrument.name;
                }
                if ((i & 4) != 0) {
                    str3 = instrument.displayName;
                }
                if ((i & 8) != 0) {
                    str4 = instrument.isin;
                }
                if ((i & 16) != 0) {
                    str5 = instrument.assetClassId;
                }
                if ((i & 32) != 0) {
                    str6 = instrument.logo;
                }
                if ((i & 64) != 0) {
                    assetType = instrument.assetType;
                }
                if ((i & 128) != 0) {
                    str7 = instrument.currency;
                }
                AssetType assetType2 = assetType;
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                return instrument.copy(str, str2, str3, str4, str9, str10, assetType2, str8);
            }

            @SerialName("assetClassId")
            public static /* synthetic */ void getAssetClassId$annotations() {
            }

            @SerialName("assetType")
            public static /* synthetic */ void getAssetType$annotations() {
            }

            @SerialName("currency")
            public static /* synthetic */ void getCurrency$annotations() {
            }

            @SerialName("displayName")
            public static /* synthetic */ void getDisplayName$annotations() {
            }

            @SerialName("id")
            public static /* synthetic */ void getId$annotations() {
            }

            @SerialName("isin")
            public static /* synthetic */ void getIsin$annotations() {
            }

            @SerialName("logo")
            public static /* synthetic */ void getLogo$annotations() {
            }

            @SerialName("name")
            public static /* synthetic */ void getName$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* renamed from: component3, reason: from getter */
            public final String getDisplayName() {
                return this.displayName;
            }

            /* renamed from: component4, reason: from getter */
            public final String getIsin() {
                return this.isin;
            }

            /* renamed from: component5, reason: from getter */
            public final String getAssetClassId() {
                return this.assetClassId;
            }

            /* renamed from: component6, reason: from getter */
            public final String getLogo() {
                return this.logo;
            }

            /* renamed from: component7, reason: from getter */
            public final AssetType getAssetType() {
                return this.assetType;
            }

            /* renamed from: component8, reason: from getter */
            public final String getCurrency() {
                return this.currency;
            }

            public final Instrument copy(String id, String name, String displayName, String isin, String assetClassId, String logo, AssetType assetType, String currency) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
                return new Instrument(id, name, displayName, isin, assetClassId, logo, assetType, currency);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Instrument)) {
                    return false;
                }
                Instrument instrument = (Instrument) other;
                return Intrinsics.areEqual(this.id, instrument.id) && Intrinsics.areEqual(this.name, instrument.name) && Intrinsics.areEqual(this.displayName, instrument.displayName) && Intrinsics.areEqual(this.isin, instrument.isin) && Intrinsics.areEqual(this.assetClassId, instrument.assetClassId) && Intrinsics.areEqual(this.logo, instrument.logo) && this.assetType == instrument.assetType && Intrinsics.areEqual(this.currency, instrument.currency);
            }

            public int hashCode() {
                int hashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
                String str = this.displayName;
                int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isin.hashCode()) * 31) + this.assetClassId.hashCode()) * 31;
                String str2 = this.logo;
                int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                AssetType assetType = this.assetType;
                int hashCode4 = (hashCode3 + (assetType == null ? 0 : assetType.hashCode())) * 31;
                String str3 = this.currency;
                return hashCode4 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Instrument(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ", isin=" + this.isin + ", assetClassId=" + this.assetClassId + ", logo=" + this.logo + ", assetType=" + this.assetType + ", currency=" + this.currency + ")";
            }

            /* compiled from: Portfolio.kt */
            @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Instrument> serializer() {
                    return Portfolio$Holding$Instrument$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Instrument(int i, String str, String str2, String str3, String str4, String str5, String str6, AssetType assetType, String str7, SerializationConstructorMarker serializationConstructorMarker) {
                if (255 != (i & 255)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 255, Portfolio$Holding$Instrument$$serializer.INSTANCE.getDescriptor());
                }
                this.id = str;
                this.name = str2;
                this.displayName = str3;
                this.isin = str4;
                this.assetClassId = str5;
                this.logo = str6;
                this.assetType = assetType;
                this.currency = str7;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(Instrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeStringElement(serialDesc, 0, self.id);
                output.encodeStringElement(serialDesc, 1, self.name);
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.displayName);
                output.encodeStringElement(serialDesc, 3, self.isin);
                output.encodeStringElement(serialDesc, 4, self.assetClassId);
                output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.logo);
                output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.assetType);
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.currency);
            }

            public Instrument(String id, String name, String str, String isin, String assetClassId, String str2, AssetType assetType, String str3) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(isin, "isin");
                Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
                this.id = id;
                this.name = name;
                this.displayName = str;
                this.isin = isin;
                this.assetClassId = assetClassId;
                this.logo = str2;
                this.assetType = assetType;
                this.currency = str3;
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public final String getIsin() {
                return this.isin;
            }

            public final String getAssetClassId() {
                return this.assetClassId;
            }

            public final String getLogo() {
                return this.logo;
            }

            public final AssetType getAssetType() {
                return this.assetType;
            }

            public final String getCurrency() {
                return this.currency;
            }
        }
    }

    /* compiled from: Portfolio.kt */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J;\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\tHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u001d¨\u00065"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;", "", "modelPortfolioId", "", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;", "currentSuitability", "Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "timeHorizonYears", "", "maxPortfolioLevels", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;II)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;IILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelPortfolioId$annotations", "()V", "getModelPortfolioId", "()Ljava/lang/String;", "getRecommendation$annotations", "getRecommendation", "()Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;", "getCurrentSuitability$annotations", "getCurrentSuitability", "()Lcom/moneyfarm/data/publicApi/Portfolio$Suitability;", "getTimeHorizonYears$annotations", "getTimeHorizonYears", "()I", "getMaxPortfolioLevels$annotations", "getMaxPortfolioLevels", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Metadata {

        @SerializedName("suitabilityStatus")
        private final Suitability currentSuitability;

        @SerializedName("maxPortfolioLevels")
        private final int maxPortfolioLevels;

        @SerializedName("modelPortfolioId")
        private final String modelPortfolioId;

        @SerializedName(NotificationCompat.CATEGORY_RECOMMENDATION)
        private final Recommendation recommendation;

        @SerializedName("timeHorizonYears")
        private final int timeHorizonYears;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Portfolio$Metadata$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Portfolio.Metadata._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Portfolio.Suitability", Suitability.values(), new String[]{"unsuitable-conservative", "suitable-conservative", "suitable-lower-risk", "suitable-recommended-risk", "suitable-higher-risk", "suitable-aggressive", "unsuitable-aggressive"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, Recommendation recommendation, Suitability suitability, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = metadata.modelPortfolioId;
            }
            if ((i3 & 2) != 0) {
                recommendation = metadata.recommendation;
            }
            if ((i3 & 4) != 0) {
                suitability = metadata.currentSuitability;
            }
            if ((i3 & 8) != 0) {
                i = metadata.timeHorizonYears;
            }
            if ((i3 & 16) != 0) {
                i2 = metadata.maxPortfolioLevels;
            }
            int i4 = i2;
            Suitability suitability2 = suitability;
            return metadata.copy(str, recommendation, suitability2, i, i4);
        }

        @SerialName("suitabilityStatus")
        public static /* synthetic */ void getCurrentSuitability$annotations() {
        }

        @SerialName("maxPortfolioLevels")
        public static /* synthetic */ void getMaxPortfolioLevels$annotations() {
        }

        @SerialName("modelPortfolioId")
        public static /* synthetic */ void getModelPortfolioId$annotations() {
        }

        @SerialName(NotificationCompat.CATEGORY_RECOMMENDATION)
        public static /* synthetic */ void getRecommendation$annotations() {
        }

        @SerialName("timeHorizonYears")
        public static /* synthetic */ void getTimeHorizonYears$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final Recommendation getRecommendation() {
            return this.recommendation;
        }

        /* renamed from: component3, reason: from getter */
        public final Suitability getCurrentSuitability() {
            return this.currentSuitability;
        }

        /* renamed from: component4, reason: from getter */
        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        /* renamed from: component5, reason: from getter */
        public final int getMaxPortfolioLevels() {
            return this.maxPortfolioLevels;
        }

        public final Metadata copy(String modelPortfolioId, Recommendation recommendation, Suitability currentSuitability, int timeHorizonYears, int maxPortfolioLevels) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(recommendation, "recommendation");
            Intrinsics.checkNotNullParameter(currentSuitability, "currentSuitability");
            return new Metadata(modelPortfolioId, recommendation, currentSuitability, timeHorizonYears, maxPortfolioLevels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.areEqual(this.modelPortfolioId, metadata.modelPortfolioId) && Intrinsics.areEqual(this.recommendation, metadata.recommendation) && this.currentSuitability == metadata.currentSuitability && this.timeHorizonYears == metadata.timeHorizonYears && this.maxPortfolioLevels == metadata.maxPortfolioLevels;
        }

        public int hashCode() {
            return (((((((this.modelPortfolioId.hashCode() * 31) + this.recommendation.hashCode()) * 31) + this.currentSuitability.hashCode()) * 31) + Integer.hashCode(this.timeHorizonYears)) * 31) + Integer.hashCode(this.maxPortfolioLevels);
        }

        public String toString() {
            return "Metadata(modelPortfolioId=" + this.modelPortfolioId + ", recommendation=" + this.recommendation + ", currentSuitability=" + this.currentSuitability + ", timeHorizonYears=" + this.timeHorizonYears + ", maxPortfolioLevels=" + this.maxPortfolioLevels + ")";
        }

        /* compiled from: Portfolio.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Portfolio$Metadata$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Metadata> serializer() {
                return Portfolio$Metadata$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Metadata(int i, String str, Recommendation recommendation, Suitability suitability, int i2, int i3, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, Portfolio$Metadata$$serializer.INSTANCE.getDescriptor());
            }
            this.modelPortfolioId = str;
            this.recommendation = recommendation;
            this.currentSuitability = suitability;
            this.timeHorizonYears = i2;
            this.maxPortfolioLevels = i3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Metadata self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.modelPortfolioId);
            output.encodeSerializableElement(serialDesc, 1, Portfolio$Recommendation$$serializer.INSTANCE, self.recommendation);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.currentSuitability);
            output.encodeIntElement(serialDesc, 3, self.timeHorizonYears);
            output.encodeIntElement(serialDesc, 4, self.maxPortfolioLevels);
        }

        public Metadata(String modelPortfolioId, Recommendation recommendation, Suitability currentSuitability, int i, int i2) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(recommendation, "recommendation");
            Intrinsics.checkNotNullParameter(currentSuitability, "currentSuitability");
            this.modelPortfolioId = modelPortfolioId;
            this.recommendation = recommendation;
            this.currentSuitability = currentSuitability;
            this.timeHorizonYears = i;
            this.maxPortfolioLevels = i2;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final Recommendation getRecommendation() {
            return this.recommendation;
        }

        public final Suitability getCurrentSuitability() {
            return this.currentSuitability;
        }

        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        public final int getMaxPortfolioLevels() {
            return this.maxPortfolioLevels;
        }
    }
}
