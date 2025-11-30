package com.moneyfarm.sections.instrument.corporateactions;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NamedNavArgumentKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavType;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.utils.serializer.BigDecimalSerializer;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* compiled from: CorporateActionDetailsRoute.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00062\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0003\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute;", "", "Main", "OptionsPicker", "ElectOption", "ElectResult", "Companion", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public interface CorporateActionDetailsRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: CorporateActionDetailsRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<CorporateActionDetailsRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute", Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(ElectOption.class), Reflection.getOrCreateKotlinClass(ElectResult.class), Reflection.getOrCreateKotlinClass(Main.class)}, new KSerializer[]{CorporateActionDetailsRoute$ElectOption$$serializer.INSTANCE, CorporateActionDetailsRoute$ElectResult$$serializer.INSTANCE, CorporateActionDetailsRoute$Main$$serializer.INSTANCE}, new Annotation[0]);
        }
    }

    /* compiled from: CorporateActionDetailsRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute;", "instrumentId", "", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, "portfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId", "()Ljava/lang/String;", "getCorporateActionId", "getPortfolioId", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Main implements CorporateActionDetailsRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String corporateActionId;
        private final String instrumentId;
        private final String portfolioId;

        public static /* synthetic */ Main copy$default(Main main, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = main.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = main.corporateActionId;
            }
            if ((i & 4) != 0) {
                str3 = main.portfolioId;
            }
            return main.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final Main copy(String instrumentId, String corporateActionId, String portfolioId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            return new Main(instrumentId, corporateActionId, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Main)) {
                return false;
            }
            Main main = (Main) other;
            return Intrinsics.areEqual(this.instrumentId, main.instrumentId) && Intrinsics.areEqual(this.corporateActionId, main.corporateActionId) && Intrinsics.areEqual(this.portfolioId, main.portfolioId);
        }

        public int hashCode() {
            int hashCode = ((this.instrumentId.hashCode() * 31) + this.corporateActionId.hashCode()) * 31;
            String str = this.portfolioId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Main(instrumentId=" + this.instrumentId + ", corporateActionId=" + this.corporateActionId + ", portfolioId=" + this.portfolioId + ")";
        }

        /* compiled from: CorporateActionDetailsRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Main> serializer() {
                return CorporateActionDetailsRoute$Main$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Main(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, CorporateActionDetailsRoute$Main$$serializer.INSTANCE.getDescriptor());
            }
            this.instrumentId = str;
            this.corporateActionId = str2;
            this.portfolioId = str3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Main self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.instrumentId);
            output.encodeStringElement(serialDesc, 1, self.corporateActionId);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.portfolioId);
        }

        public Main(String instrumentId, String corporateActionId, String str) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            this.instrumentId = instrumentId;
            this.corporateActionId = corporateActionId;
            this.portfolioId = str;
        }

        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: CorporateActionDetailsRoute.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002&'B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$OptionsPicker;", "", "instrumentId", "", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, RRWebOptionsEvent.EVENT_TAG, "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId", "()Ljava/lang/String;", "getCorporateActionId", "getOptions", "()Ljava/util/List;", "buildRoute", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "Companion", "$serializer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class OptionsPicker {
        private static final String ROUTE_DATA_KEY = "routeData";
        private static final String ROUTE_PATH = "options_picker";
        private final String corporateActionId;
        private final String instrumentId;
        private final List<CorporateActionPortfolioElectOptionsUIModel> options;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute$OptionsPicker$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = CorporateActionDetailsRoute.OptionsPicker._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(CorporateActionPortfolioElectOptionsUIModel$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OptionsPicker copy$default(OptionsPicker optionsPicker, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = optionsPicker.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = optionsPicker.corporateActionId;
            }
            if ((i & 4) != 0) {
                list = optionsPicker.options;
            }
            return optionsPicker.copy(str, str2, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        public final List<CorporateActionPortfolioElectOptionsUIModel> component3() {
            return this.options;
        }

        public final OptionsPicker copy(String instrumentId, String corporateActionId, List<CorporateActionPortfolioElectOptionsUIModel> options) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            Intrinsics.checkNotNullParameter(options, "options");
            return new OptionsPicker(instrumentId, corporateActionId, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OptionsPicker)) {
                return false;
            }
            OptionsPicker optionsPicker = (OptionsPicker) other;
            return Intrinsics.areEqual(this.instrumentId, optionsPicker.instrumentId) && Intrinsics.areEqual(this.corporateActionId, optionsPicker.corporateActionId) && Intrinsics.areEqual(this.options, optionsPicker.options);
        }

        public int hashCode() {
            return (((this.instrumentId.hashCode() * 31) + this.corporateActionId.hashCode()) * 31) + this.options.hashCode();
        }

        public String toString() {
            return "OptionsPicker(instrumentId=" + this.instrumentId + ", corporateActionId=" + this.corporateActionId + ", options=" + this.options + ")";
        }

        public /* synthetic */ OptionsPicker(int i, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, CorporateActionDetailsRoute$OptionsPicker$$serializer.INSTANCE.getDescriptor());
            }
            this.instrumentId = str;
            this.corporateActionId = str2;
            this.options = list;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(OptionsPicker self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.instrumentId);
            output.encodeStringElement(serialDesc, 1, self.corporateActionId);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.options);
        }

        public OptionsPicker(String instrumentId, String corporateActionId, List<CorporateActionPortfolioElectOptionsUIModel> options) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            Intrinsics.checkNotNullParameter(options, "options");
            this.instrumentId = instrumentId;
            this.corporateActionId = corporateActionId;
            this.options = options;
        }

        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final List<CorporateActionPortfolioElectOptionsUIModel> getOptions() {
            return this.options;
        }

        public final String buildRoute() {
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return "options_picker/" + companion.encodeToString(INSTANCE.serializer(), this);
        }

        /* compiled from: CorporateActionDetailsRoute.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$OptionsPicker$Companion;", "", "<init>", "()V", "ROUTE_PATH", "", "ROUTE_DATA_KEY", "routeTemplate", "getRouteTemplate", "()Ljava/lang/String;", "arguments", "", "Landroidx/navigation/NamedNavArgument;", "getArguments", "()Ljava/util/List;", "fromNavBackStackEntry", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$OptionsPicker;", "backStackEntry", "Landroidx/navigation/NavBackStackEntry;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<OptionsPicker> serializer() {
                return CorporateActionDetailsRoute$OptionsPicker$$serializer.INSTANCE;
            }

            public final String getRouteTemplate() {
                return "options_picker/{routeData}";
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit _get_arguments_$lambda$0(NavArgumentBuilder navArgument) {
                Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
                navArgument.setType(NavType.StringType);
                return Unit.INSTANCE;
            }

            public final List<NamedNavArgument> getArguments() {
                return CollectionsKt.listOf(NamedNavArgumentKt.navArgument(OptionsPicker.ROUTE_DATA_KEY, new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute$OptionsPicker$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit _get_arguments_$lambda$0;
                        _get_arguments_$lambda$0 = CorporateActionDetailsRoute.OptionsPicker.Companion._get_arguments_$lambda$0((NavArgumentBuilder) obj);
                        return _get_arguments_$lambda$0;
                    }
                }));
            }

            public final OptionsPicker fromNavBackStackEntry(NavBackStackEntry backStackEntry) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                Json.Companion companion = Json.INSTANCE;
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString(OptionsPicker.ROUTE_DATA_KEY) : null;
                if (string == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                companion.getSerializersModule();
                return (OptionsPicker) companion.decodeFromString(OptionsPicker.INSTANCE.serializer(), string);
            }
        }
    }

    /* compiled from: CorporateActionDetailsRoute.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute;", "instrumentId", "", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, "portfolioId", "option", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId", "()Ljava/lang/String;", "getCorporateActionId", "getPortfolioId", "getOption", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ElectOption implements CorporateActionDetailsRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String corporateActionId;
        private final String instrumentId;
        private final CorporateActionElectOptionUIModel option;
        private final String portfolioId;

        public static /* synthetic */ ElectOption copy$default(ElectOption electOption, String str, String str2, String str3, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = electOption.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = electOption.corporateActionId;
            }
            if ((i & 4) != 0) {
                str3 = electOption.portfolioId;
            }
            if ((i & 8) != 0) {
                corporateActionElectOptionUIModel = electOption.option;
            }
            return electOption.copy(str, str2, str3, corporateActionElectOptionUIModel);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component4, reason: from getter */
        public final CorporateActionElectOptionUIModel getOption() {
            return this.option;
        }

        public final ElectOption copy(String instrumentId, String corporateActionId, String portfolioId, CorporateActionElectOptionUIModel option) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(option, "option");
            return new ElectOption(instrumentId, corporateActionId, portfolioId, option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ElectOption)) {
                return false;
            }
            ElectOption electOption = (ElectOption) other;
            return Intrinsics.areEqual(this.instrumentId, electOption.instrumentId) && Intrinsics.areEqual(this.corporateActionId, electOption.corporateActionId) && Intrinsics.areEqual(this.portfolioId, electOption.portfolioId) && Intrinsics.areEqual(this.option, electOption.option);
        }

        public int hashCode() {
            return (((((this.instrumentId.hashCode() * 31) + this.corporateActionId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.option.hashCode();
        }

        public String toString() {
            return "ElectOption(instrumentId=" + this.instrumentId + ", corporateActionId=" + this.corporateActionId + ", portfolioId=" + this.portfolioId + ", option=" + this.option + ")";
        }

        /* compiled from: CorporateActionDetailsRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ElectOption> serializer() {
                return CorporateActionDetailsRoute$ElectOption$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ElectOption(int i, String str, String str2, String str3, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, CorporateActionDetailsRoute$ElectOption$$serializer.INSTANCE.getDescriptor());
            }
            this.instrumentId = str;
            this.corporateActionId = str2;
            this.portfolioId = str3;
            this.option = corporateActionElectOptionUIModel;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(ElectOption self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.instrumentId);
            output.encodeStringElement(serialDesc, 1, self.corporateActionId);
            output.encodeStringElement(serialDesc, 2, self.portfolioId);
            output.encodeSerializableElement(serialDesc, 3, CorporateActionElectOptionUIModel$$serializer.INSTANCE, self.option);
        }

        public ElectOption(String instrumentId, String corporateActionId, String portfolioId, CorporateActionElectOptionUIModel option) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(option, "option");
            this.instrumentId = instrumentId;
            this.corporateActionId = corporateActionId;
            this.portfolioId = portfolioId;
            this.option = option;
        }

        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final CorporateActionElectOptionUIModel getOption() {
            return this.option;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: CorporateActionDetailsRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0087@\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute;", "args", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;)Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "instrumentId", "", "getInstrumentId-impl", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;)Ljava/lang/String;", "portfolioId", "getPortfolioId-impl", "quantity", "Ljava/math/BigDecimal;", "getQuantity-impl", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;)Ljava/math/BigDecimal;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;)I", "toString", "toString-impl", "ArgsWrapper", "Companion", "$serializer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class ElectResult implements CorporateActionDetailsRoute {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ArgsWrapper args;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ ElectResult m19114boximpl(ArgsWrapper argsWrapper) {
            return new ElectResult(argsWrapper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: constructor-impl, reason: not valid java name */
        public static ArgsWrapper m19115constructorimpl(ArgsWrapper argsWrapper) {
            return argsWrapper;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19116equalsimpl(ArgsWrapper argsWrapper, Object obj) {
            return (obj instanceof ElectResult) && Intrinsics.areEqual(argsWrapper, ((ElectResult) obj).getArgs());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19117equalsimpl0(ArgsWrapper argsWrapper, ArgsWrapper argsWrapper2) {
            return Intrinsics.areEqual(argsWrapper, argsWrapper2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19121hashCodeimpl(ArgsWrapper argsWrapper) {
            return argsWrapper.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19122toStringimpl(ArgsWrapper argsWrapper) {
            return "ElectResult(args=" + argsWrapper + ")";
        }

        public boolean equals(Object obj) {
            return m19116equalsimpl(this.args, obj);
        }

        public int hashCode() {
            return m19121hashCodeimpl(this.args);
        }

        public String toString() {
            return m19122toStringimpl(this.args);
        }

        /* renamed from: unbox-impl, reason: not valid java name and from getter */
        public final /* synthetic */ ArgsWrapper getArgs() {
            return this.args;
        }

        private /* synthetic */ ElectResult(ArgsWrapper argsWrapper) {
            this.args = argsWrapper;
        }

        /* renamed from: getInstrumentId-impl, reason: not valid java name */
        public static final String m19118getInstrumentIdimpl(ArgsWrapper argsWrapper) {
            return argsWrapper.getInstrumentId();
        }

        /* renamed from: getPortfolioId-impl, reason: not valid java name */
        public static final String m19119getPortfolioIdimpl(ArgsWrapper argsWrapper) {
            return argsWrapper.getPortfolioId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CorporateActionDetailsRoute.kt */
        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 '2\u00020\u0001:\u0002&'B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "", "instrumentId", "", "portfolioId", "quantity", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstrumentId", "()Ljava/lang/String;", "getPortfolioId", "getQuantity$annotations", "()V", "getQuantity", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes10.dex */
        public static final /* data */ class ArgsWrapper {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String instrumentId;
            private final String portfolioId;
            private final BigDecimal quantity;

            public static /* synthetic */ ArgsWrapper copy$default(ArgsWrapper argsWrapper, String str, String str2, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = argsWrapper.instrumentId;
                }
                if ((i & 2) != 0) {
                    str2 = argsWrapper.portfolioId;
                }
                if ((i & 4) != 0) {
                    bigDecimal = argsWrapper.quantity;
                }
                return argsWrapper.copy(str, str2, bigDecimal);
            }

            @Serializable(with = BigDecimalSerializer.class)
            public static /* synthetic */ void getQuantity$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getInstrumentId() {
                return this.instrumentId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            /* renamed from: component3, reason: from getter */
            public final BigDecimal getQuantity() {
                return this.quantity;
            }

            public final ArgsWrapper copy(String instrumentId, String portfolioId, BigDecimal quantity) {
                Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                return new ArgsWrapper(instrumentId, portfolioId, quantity);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ArgsWrapper)) {
                    return false;
                }
                ArgsWrapper argsWrapper = (ArgsWrapper) other;
                return Intrinsics.areEqual(this.instrumentId, argsWrapper.instrumentId) && Intrinsics.areEqual(this.portfolioId, argsWrapper.portfolioId) && Intrinsics.areEqual(this.quantity, argsWrapper.quantity);
            }

            public int hashCode() {
                int hashCode = ((this.instrumentId.hashCode() * 31) + this.portfolioId.hashCode()) * 31;
                BigDecimal bigDecimal = this.quantity;
                return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
            }

            public String toString() {
                return "ArgsWrapper(instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ", quantity=" + this.quantity + ")";
            }

            /* compiled from: CorporateActionDetailsRoute.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<ArgsWrapper> serializer() {
                    return CorporateActionDetailsRoute$ElectResult$ArgsWrapper$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ ArgsWrapper(int i, String str, String str2, BigDecimal bigDecimal, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, CorporateActionDetailsRoute$ElectResult$ArgsWrapper$$serializer.INSTANCE.getDescriptor());
                }
                this.instrumentId = str;
                this.portfolioId = str2;
                this.quantity = bigDecimal;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_playStoreRelease(ArgsWrapper self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.instrumentId);
                output.encodeStringElement(serialDesc, 1, self.portfolioId);
                output.encodeNullableSerializableElement(serialDesc, 2, BigDecimalSerializer.INSTANCE, self.quantity);
            }

            public ArgsWrapper(String instrumentId, String portfolioId, BigDecimal bigDecimal) {
                Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                this.instrumentId = instrumentId;
                this.portfolioId = portfolioId;
                this.quantity = bigDecimal;
            }

            public final String getInstrumentId() {
                return this.instrumentId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final BigDecimal getQuantity() {
                return this.quantity;
            }
        }

        /* renamed from: getQuantity-impl, reason: not valid java name */
        public static final BigDecimal m19120getQuantityimpl(ArgsWrapper argsWrapper) {
            return argsWrapper.getQuantity();
        }

        /* compiled from: CorporateActionDetailsRoute.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015R&\u0010\r\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0010¢\u0006\u0002\b\u00110\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$Companion;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult;", "instrumentId", "", "portfolioId", "quantity", "Ljava/math/BigDecimal;", "invoke-b6qUS2M", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "typeMap", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/NavType;", "Lkotlin/jvm/JvmSuppressWildcards;", "getTypeMap", "()Ljava/util/Map;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<ElectResult> serializer() {
                return CorporateActionDetailsRoute$ElectResult$$serializer.INSTANCE;
            }

            /* renamed from: invoke-b6qUS2M, reason: not valid java name */
            public final ArgsWrapper m19124invokeb6qUS2M(String instrumentId, String portfolioId, BigDecimal quantity) {
                Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                return ElectResult.m19115constructorimpl(new ArgsWrapper(instrumentId, portfolioId, quantity));
            }

            public final Map<KType, NavType<?>> getTypeMap() {
                KType typeOf = Reflection.typeOf(ArgsWrapper.class);
                final Json.Companion companion = Json.INSTANCE;
                final boolean z = false;
                return MapsKt.mapOf(TuplesKt.to(typeOf, new NavType<ArgsWrapper>(z) { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute$ElectResult$Companion$special$$inlined$serializableType$default$1
                    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute$ElectResult$ArgsWrapper] */
                    @Override // androidx.navigation.NavType
                    public CorporateActionDetailsRoute.ElectResult.ArgsWrapper get(Bundle bundle, String key) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        Intrinsics.checkNotNullParameter(key, "key");
                        String string = bundle.getString(key);
                        if (string != null) {
                            return parseValue(string);
                        }
                        return null;
                    }

                    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute$ElectResult$ArgsWrapper] */
                    @Override // androidx.navigation.NavType
                    public CorporateActionDetailsRoute.ElectResult.ArgsWrapper parseValue(String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        Json json = companion;
                        json.getSerializersModule();
                        return json.decodeFromString(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.INSTANCE.serializer(), value);
                    }

                    @Override // androidx.navigation.NavType
                    public String serializeAsValue(CorporateActionDetailsRoute.ElectResult.ArgsWrapper value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        Json json = companion;
                        json.getSerializersModule();
                        return json.encodeToString(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.INSTANCE.serializer(), value);
                    }

                    @Override // androidx.navigation.NavType
                    public void put(Bundle bundle, String key, CorporateActionDetailsRoute.ElectResult.ArgsWrapper value) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        bundle.putString(key, serializeAsValue(value));
                    }
                }));
            }
        }
    }
}
