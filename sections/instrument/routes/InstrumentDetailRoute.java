package com.moneyfarm.sections.instrument.routes;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: InstrumentDetailRoute.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00052\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "", "Main", "PotentialOfPacScreen", "EtnForm", "Companion", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$EtnForm;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$Main;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public interface InstrumentDetailRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: InstrumentDetailRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<InstrumentDetailRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute", Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(EtnForm.class), Reflection.getOrCreateKotlinClass(Main.class), Reflection.getOrCreateKotlinClass(PotentialOfPacScreen.class)}, new KSerializer[]{new ObjectSerializer("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute.EtnForm", EtnForm.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute.Main", Main.INSTANCE, new Annotation[0]), InstrumentDetailRoute$PotentialOfPacScreen$$serializer.INSTANCE}, new Annotation[0]);
        }
    }

    /* compiled from: InstrumentDetailRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$Main;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Main implements InstrumentDetailRoute {
        public static final int $stable = 0;
        public static final Main INSTANCE = new Main();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute$Main$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = InstrumentDetailRoute.Main._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Main)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -161420050;
        }

        public String toString() {
            return "Main";
        }

        private Main() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute.Main", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Main> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: InstrumentDetailRoute.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fB}\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jw\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\fHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u0006;"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "", "portfolioId", "portfolioName", "instrumentId", "title", "sector", "isin", "logoUrl", "placeholderRes", "", "textToCopy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioProductId", "()Ljava/lang/String;", "getPortfolioId", "getPortfolioName", "getInstrumentId", "getTitle", "getSector", "getIsin", "getLogoUrl", "getPlaceholderRes", "()I", "getTextToCopy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class PotentialOfPacScreen implements InstrumentDetailRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String instrumentId;
        private final String isin;
        private final String logoUrl;
        private final int placeholderRes;
        private final String portfolioId;
        private final String portfolioName;
        private final String portfolioProductId;
        private final String sector;
        private final String textToCopy;
        private final String title;

        public static /* synthetic */ PotentialOfPacScreen copy$default(PotentialOfPacScreen potentialOfPacScreen, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = potentialOfPacScreen.portfolioProductId;
            }
            if ((i2 & 2) != 0) {
                str2 = potentialOfPacScreen.portfolioId;
            }
            if ((i2 & 4) != 0) {
                str3 = potentialOfPacScreen.portfolioName;
            }
            if ((i2 & 8) != 0) {
                str4 = potentialOfPacScreen.instrumentId;
            }
            if ((i2 & 16) != 0) {
                str5 = potentialOfPacScreen.title;
            }
            if ((i2 & 32) != 0) {
                str6 = potentialOfPacScreen.sector;
            }
            if ((i2 & 64) != 0) {
                str7 = potentialOfPacScreen.isin;
            }
            if ((i2 & 128) != 0) {
                str8 = potentialOfPacScreen.logoUrl;
            }
            if ((i2 & 256) != 0) {
                i = potentialOfPacScreen.placeholderRes;
            }
            if ((i2 & 512) != 0) {
                str9 = potentialOfPacScreen.textToCopy;
            }
            int i3 = i;
            String str10 = str9;
            String str11 = str7;
            String str12 = str8;
            String str13 = str5;
            String str14 = str6;
            return potentialOfPacScreen.copy(str, str2, str3, str4, str13, str14, str11, str12, i3, str10);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        /* renamed from: component10, reason: from getter */
        public final String getTextToCopy() {
            return this.textToCopy;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component6, reason: from getter */
        public final String getSector() {
            return this.sector;
        }

        /* renamed from: component7, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        /* renamed from: component8, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        /* renamed from: component9, reason: from getter */
        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        public final PotentialOfPacScreen copy(String portfolioProductId, String portfolioId, String portfolioName, String instrumentId, String title, String sector, String isin, String logoUrl, int placeholderRes, String textToCopy) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new PotentialOfPacScreen(portfolioProductId, portfolioId, portfolioName, instrumentId, title, sector, isin, logoUrl, placeholderRes, textToCopy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PotentialOfPacScreen)) {
                return false;
            }
            PotentialOfPacScreen potentialOfPacScreen = (PotentialOfPacScreen) other;
            return Intrinsics.areEqual(this.portfolioProductId, potentialOfPacScreen.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, potentialOfPacScreen.portfolioId) && Intrinsics.areEqual(this.portfolioName, potentialOfPacScreen.portfolioName) && Intrinsics.areEqual(this.instrumentId, potentialOfPacScreen.instrumentId) && Intrinsics.areEqual(this.title, potentialOfPacScreen.title) && Intrinsics.areEqual(this.sector, potentialOfPacScreen.sector) && Intrinsics.areEqual(this.isin, potentialOfPacScreen.isin) && Intrinsics.areEqual(this.logoUrl, potentialOfPacScreen.logoUrl) && this.placeholderRes == potentialOfPacScreen.placeholderRes && Intrinsics.areEqual(this.textToCopy, potentialOfPacScreen.textToCopy);
        }

        public int hashCode() {
            int hashCode = ((((((this.portfolioProductId.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.instrumentId.hashCode()) * 31;
            String str = this.title;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.sector;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.isin;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.logoUrl;
            int hashCode5 = (((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.placeholderRes)) * 31;
            String str5 = this.textToCopy;
            return hashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "PotentialOfPacScreen(portfolioProductId=" + this.portfolioProductId + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", instrumentId=" + this.instrumentId + ", title=" + this.title + ", sector=" + this.sector + ", isin=" + this.isin + ", logoUrl=" + this.logoUrl + ", placeholderRes=" + this.placeholderRes + ", textToCopy=" + this.textToCopy + ")";
        }

        /* compiled from: InstrumentDetailRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PotentialOfPacScreen> serializer() {
                return InstrumentDetailRoute$PotentialOfPacScreen$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PotentialOfPacScreen(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, SerializationConstructorMarker serializationConstructorMarker) {
            if (1023 != (i & 1023)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1023, InstrumentDetailRoute$PotentialOfPacScreen$$serializer.INSTANCE.getDescriptor());
            }
            this.portfolioProductId = str;
            this.portfolioId = str2;
            this.portfolioName = str3;
            this.instrumentId = str4;
            this.title = str5;
            this.sector = str6;
            this.isin = str7;
            this.logoUrl = str8;
            this.placeholderRes = i2;
            this.textToCopy = str9;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(PotentialOfPacScreen self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.portfolioProductId);
            output.encodeStringElement(serialDesc, 1, self.portfolioId);
            output.encodeStringElement(serialDesc, 2, self.portfolioName);
            output.encodeStringElement(serialDesc, 3, self.instrumentId);
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.title);
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.sector);
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.isin);
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.logoUrl);
            output.encodeIntElement(serialDesc, 8, self.placeholderRes);
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.textToCopy);
        }

        public PotentialOfPacScreen(String portfolioProductId, String portfolioId, String portfolioName, String instrumentId, String str, String str2, String str3, String str4, int i, String str5) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.portfolioProductId = portfolioProductId;
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.instrumentId = instrumentId;
            this.title = str;
            this.sector = str2;
            this.isin = str3;
            this.logoUrl = str4;
            this.placeholderRes = i;
            this.textToCopy = str5;
        }

        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSector() {
            return this.sector;
        }

        public final String getIsin() {
            return this.isin;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        public final String getTextToCopy() {
            return this.textToCopy;
        }
    }

    /* compiled from: InstrumentDetailRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$EtnForm;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class EtnForm implements InstrumentDetailRoute {
        public static final int $stable = 0;
        public static final EtnForm INSTANCE = new EtnForm();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute$EtnForm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = InstrumentDetailRoute.EtnForm._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EtnForm)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -758910034;
        }

        public String toString() {
            return "EtnForm";
        }

        private EtnForm() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute.EtnForm", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<EtnForm> serializer() {
            return get$cachedSerializer();
        }
    }
}
