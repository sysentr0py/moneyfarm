package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.IFeatureProvider;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import defpackage.isNotAttached;
import io.sentry.ProfileChunk;
import io.sentry.ProfilingTraceData;
import io.sentry.SentryBaseEvent;
import io.split.android.client.SplitClient;
import io.split.android.client.SplitClientConfig;
import io.split.android.client.SplitFactory;
import io.split.android.client.SplitFactoryBuilder;
import io.split.android.client.SplitResult;
import io.split.android.client.api.Key;
import io.split.android.client.events.SplitEvent;
import io.split.android.client.events.SplitEventTask;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;

/* compiled from: SplitIOFacility.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001OB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010,\u001a\u00020-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002000/H\u0007J(\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002000/2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002000/H\u0002J\u0017\u00102\u001a\u0004\u0018\u0001032\u0006\u0010,\u001a\u00020-H\u0016¢\u0006\u0002\u00104J/\u00105\u001a\u0004\u0018\u0001H6\"\b\b\u0000\u00106*\u0002002\u0006\u0010,\u001a\u00020-2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H608H\u0016¢\u0006\u0002\u00109J/\u0010:\u001a\u0004\u0018\u0001H6\"\b\b\u0000\u00106*\u0002002\u0006\u0010,\u001a\u00020-2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H608H\u0016¢\u0006\u0002\u00109JR\u0010;\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u0001H<\u0012\u0006\u0012\u0004\u0018\u0001H=\u0018\u00010\t\"\b\b\u0000\u0010<*\u000200\"\b\b\u0001\u0010=*\u0002002\u0006\u0010,\u001a\u00020-2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H<082\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H=08H\u0016J,\u0010@\u001a\u0004\u0018\u0001H6\"\b\b\u0000\u00106*\u000200*\u00020\u000b2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H608H\u0082\b¢\u0006\u0002\u0010AJ&\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u0002032\f\u0010F\u001a\b\u0012\u0004\u0012\u00020C0GH\u0002J\u001e\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020J2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020C0GH\u0016J(\u0010K\u001a\u00020C2\b\u0010L\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020M2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020C0GH\u0016J\b\u0010N\u001a\u00020CH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R2\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R2\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR&\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b \u0010\r\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR$\u0010#\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR&\u0010'\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001e¨\u0006P"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/SplitIOFacility;", "Lcom/moneyfarm/core/facilities/featureproviding/IFeatureProvider;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getApplication", "()Landroid/app/Application;", "guestClient", "Lkotlin/Pair;", "Lio/split/android/client/SplitClient;", "", "getGuestClient$annotations", "()V", "getGuestClient", "()Lkotlin/Pair;", "setGuestClient", "(Lkotlin/Pair;)V", "userClient", "getUserClient$annotations", "getUserClient", "setUserClient", "client", "getClient$annotations", "getClient", "platform", "getPlatform$annotations", "getPlatform", "()Ljava/lang/String;", "setPlatform", "(Ljava/lang/String;)V", "partner", "getPartner$annotations", "getPartner", "setPartner", "segment", "getSegment$annotations", "getSegment", "setSegment", "wealthTier", "getWealthTier$annotations", "getWealthTier", "setWealthTier", "getTreatment", "feature", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "attributes", "", "", "createSplitArguments", Constants.ENABLE_DISABLE, "", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;)Ljava/lang/Boolean;", "getBehaviourValueOrNull", ExifInterface.GPS_DIRECTION_TRUE, "kClass", "Lkotlin/reflect/KClass;", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "getBehaviourConfigOrNull", "getBehaviourValueConfigOrNull", "Value", "Config", "valueKClass", "configKClass", "parseOrNull", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "initClient", "", "id", "guest", "onComplete", "Lkotlin/Function0;", "setUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "setGuest", "guestId", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "reset", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SplitIOFacility implements IFeatureProvider {
    private static final String DEFAULT_SEGMENT = "unknown";
    private final Application application;
    private Pair<? extends SplitClient, String> guestClient;
    private String partner;
    private String platform;
    private String segment;
    private Pair<? extends SplitClient, String> userClient;
    private String wealthTier;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int timeout = 2500;

    public static /* synthetic */ void getClient$annotations() {
    }

    public static /* synthetic */ void getGuestClient$annotations() {
    }

    public static /* synthetic */ void getPartner$annotations() {
    }

    public static /* synthetic */ void getPlatform$annotations() {
    }

    public static /* synthetic */ void getSegment$annotations() {
    }

    public static /* synthetic */ void getUserClient$annotations() {
    }

    public static /* synthetic */ void getWealthTier$annotations() {
    }

    public SplitIOFacility(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.segment = "unknown";
    }

    public final Application getApplication() {
        return this.application;
    }

    /* compiled from: SplitIOFacility.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\u0005J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0007J@\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/SplitIOFacility$Companion;", "", "<init>", "()V", ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, "", "getTimeout$annotations", "getTimeout", "()I", "DEFAULT_SEGMENT", "", "getAppVersion", RemoteConfigConstants.RequestFieldKey.APP_VERSION, "trackFeature", "", "feature", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "treatment", "args", "", "userId", "guest", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getTimeout$annotations() {
        }

        private Companion() {
        }

        public final int getTimeout() {
            return SplitIOFacility.timeout;
        }

        public final int getAppVersion() {
            return getAppVersion(BuildConfig.VERSION_NAME);
        }

        private static final String getAppVersion$validate(String str) {
            if (str == null) {
                return "";
            }
            String str2 = str;
            int length = str2.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                char charAt = str2.charAt(i);
                if (!Character.isDigit(charAt) && charAt != '.') {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                str = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            return str == null ? "" : str;
        }

        public final int getAppVersion(String appVersion) {
            int intValue;
            int i;
            Integer intOrNull;
            Integer intOrNull2;
            Integer intOrNull3;
            int i2 = 0;
            if (appVersion == null) {
                i = 0;
                intValue = 0;
            } else {
                List split$default = StringsKt.split$default((CharSequence) getAppVersion$validate(appVersion), new String[]{FileUtils.HIDDEN_PREFIX}, false, 0, 6, (Object) null);
                String str = (String) CollectionsKt.getOrNull(split$default, 0);
                int intValue2 = (str == null || (intOrNull3 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull3.intValue();
                String str2 = (String) CollectionsKt.getOrNull(split$default, 1);
                intValue = (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
                String str3 = (String) CollectionsKt.getOrNull(split$default, 2);
                if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null) {
                    i2 = intOrNull.intValue();
                }
                i = i2;
                i2 = intValue2;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%d%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(intValue), Integer.valueOf(i)}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return Integer.parseInt(format);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void trackFeature(Feature feature, Object treatment, Map<String, ? extends Object> args, String userId, boolean guest) {
            Pair pair;
            if (!guest) {
                if ((userId != null ? StringsKt.toIntOrNull(userId) : null) != null) {
                    pair = TuplesKt.to(true, "Valid userId");
                } else {
                    pair = TuplesKt.to(false, "Not valid userId: " + userId);
                }
            } else {
                try {
                    UUID.fromString(userId == null ? "" : userId);
                    pair = TuplesKt.to(false, "Valid guestId: " + userId);
                } catch (Exception unused) {
                    pair = TuplesKt.to(false, "Not valid guestId: " + userId);
                }
            }
            boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
            String str = (String) pair.component2();
            String str2 = "Getting treatment for feature: " + feature.getKey() + " - " + str;
            if (booleanValue) {
                return;
            }
            Trackers.INSTANCE.trackException(new IllegalArgumentException(str2));
        }
    }

    public final Pair<SplitClient, String> getGuestClient() {
        return this.guestClient;
    }

    public final void setGuestClient(Pair<? extends SplitClient, String> pair) {
        this.guestClient = pair;
    }

    public final Pair<SplitClient, String> getUserClient() {
        return this.userClient;
    }

    public final void setUserClient(Pair<? extends SplitClient, String> pair) {
        this.userClient = pair;
    }

    public final Pair<SplitClient, String> getClient() {
        return this.userClient;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final String getPartner() {
        return this.partner;
    }

    public final void setPartner(String str) {
        this.partner = str;
    }

    public final String getSegment() {
        return this.segment;
    }

    public final void setSegment(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.segment = str;
    }

    public final String getWealthTier() {
        return this.wealthTier;
    }

    public final void setWealthTier(String str) {
        this.wealthTier = str;
    }

    public final String getTreatment(Feature feature, Map<String, ? extends Object> attributes) {
        SplitClient first;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Map<String, Object> createSplitArguments = createSplitArguments(attributes);
        Pair<SplitClient, String> client = getClient();
        String treatment = (client == null || (first = client.getFirst()) == null) ? null : first.getTreatment(feature.getKey(), createSplitArguments);
        Companion companion = INSTANCE;
        Pair<SplitClient, String> client2 = getClient();
        companion.trackFeature(feature, treatment, createSplitArguments, client2 != null ? client2.getSecond() : null, Intrinsics.areEqual(getClient(), this.guestClient));
        return treatment;
    }

    private final Map<String, Object> createSplitArguments(Map<String, ? extends Object> attributes) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(attributes);
        mutableMap.put("source", ProfileChunk.PLATFORM_ANDROID);
        mutableMap.put("app_version", Integer.valueOf(INSTANCE.getAppVersion()));
        String str = this.platform;
        if (str != null) {
            mutableMap.put("platform", str);
        }
        String str2 = this.partner;
        if (str2 != null) {
            mutableMap.put("partner", str2);
        }
        mutableMap.put("segment", this.segment);
        String str3 = this.wealthTier;
        if (str3 != null) {
            mutableMap.put("wealth_tier", str3);
        }
        return mutableMap;
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public Boolean isEnabled(Feature feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        String treatment = getTreatment(feature, feature.getArguments());
        if (Intrinsics.areEqual(treatment, "on")) {
            return true;
        }
        return Intrinsics.areEqual(treatment, "off") ? false : null;
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public <T> T getBehaviourValueOrNull(Feature feature, KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String treatment = getTreatment(feature, feature.getArguments());
        if (treatment == null) {
            return null;
        }
        try {
            return (T) SerializationUtils.INSTANCE.deserializeWithFallback(treatment, SerializersKt.serializerOrNull(kClass), JvmClassMappingKt.getJavaClass((KClass) kClass));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public <T> T getBehaviourConfigOrNull(Feature feature, KClass<T> kClass) {
        String config;
        SplitClient first;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Map<String, Object> createSplitArguments = createSplitArguments(feature.getArguments());
        Pair<SplitClient, String> client = getClient();
        SplitResult treatmentWithConfig = (client == null || (first = client.getFirst()) == null) ? null : first.getTreatmentWithConfig(feature.getKey(), createSplitArguments);
        Companion companion = INSTANCE;
        Pair<SplitClient, String> client2 = getClient();
        companion.trackFeature(feature, treatmentWithConfig, createSplitArguments, client2 != null ? client2.getSecond() : null, Intrinsics.areEqual(getClient(), this.guestClient));
        if (treatmentWithConfig == null || (config = treatmentWithConfig.config()) == null) {
            return null;
        }
        try {
            return (T) SerializationUtils.INSTANCE.deserializeWithFallback(config, SerializersKt.serializerOrNull(kClass), JvmClassMappingKt.getJavaClass((KClass) kClass));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083 A[ADDED_TO_REGION] */
    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <Value, Config> Pair<Value, Config> getBehaviourValueConfigOrNull(Feature feature, KClass<Value> valueKClass, KClass<Config> configKClass) {
        Object obj;
        Object obj2;
        String config;
        String treatment;
        SplitClient first;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(valueKClass, "valueKClass");
        Intrinsics.checkNotNullParameter(configKClass, "configKClass");
        Map<String, Object> createSplitArguments = createSplitArguments(feature.getArguments());
        Pair<SplitClient, String> client = getClient();
        SplitResult treatmentWithConfig = (client == null || (first = client.getFirst()) == null) ? null : first.getTreatmentWithConfig(feature.getKey(), createSplitArguments);
        Companion companion = INSTANCE;
        Pair<SplitClient, String> client2 = getClient();
        companion.trackFeature(feature, treatmentWithConfig, createSplitArguments, client2 != null ? client2.getSecond() : null, Intrinsics.areEqual(getClient(), this.guestClient));
        if (treatmentWithConfig != null && (treatment = treatmentWithConfig.treatment()) != null) {
            try {
                obj = SerializationUtils.INSTANCE.deserializeWithFallback(treatment, SerializersKt.serializerOrNull(valueKClass), JvmClassMappingKt.getJavaClass((KClass) valueKClass));
            } catch (Exception unused) {
            }
            if (treatmentWithConfig != null && (config = treatmentWithConfig.config()) != null) {
                try {
                    obj2 = SerializationUtils.INSTANCE.deserializeWithFallback(config, SerializersKt.serializerOrNull(configKClass), JvmClassMappingKt.getJavaClass((KClass) configKClass));
                } catch (Exception unused2) {
                }
                if (obj == null || obj2 != null) {
                    return TuplesKt.to(obj, obj2);
                }
                return null;
            }
            obj2 = null;
            if (obj == null) {
            }
            return TuplesKt.to(obj, obj2);
        }
        obj = null;
        if (treatmentWithConfig != null) {
            obj2 = SerializationUtils.INSTANCE.deserializeWithFallback(config, SerializersKt.serializerOrNull(configKClass), JvmClassMappingKt.getJavaClass((KClass) configKClass));
            if (obj == null) {
            }
            return TuplesKt.to(obj, obj2);
        }
        obj2 = null;
        if (obj == null) {
        }
        return TuplesKt.to(obj, obj2);
    }

    private final <T> T parseOrNull(String str, KClass<T> kClass) {
        try {
            return (T) SerializationUtils.INSTANCE.deserializeWithFallback(str, SerializersKt.serializerOrNull(kClass), JvmClassMappingKt.getJavaClass((KClass) kClass));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initClient(String id, boolean guest, Function0<Unit> onComplete) {
        SplitClientConfig.Builder builder = SplitClientConfig.builder();
        int i = timeout;
        builder.connectionTimeout(i);
        builder.readTimeout(i);
        String str = guest ? "anonymous" : null;
        if (str == null) {
            str = SentryBaseEvent.JsonKeys.USER;
        }
        builder.trafficType(str);
        try {
            final SplitFactory build = SplitFactoryBuilder.build(BuildConfig.SPLIT_IO_KEY, new Key(id), builder.build(), this.application);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = onComplete;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.moneyfarm.core.facilities.implementations.SplitIOFacility$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SplitIOFacility.initClient$lambda$7$callOnComplete(Ref.ObjectRef.this);
                }
            }, i);
            SplitClient client = build.client();
            if (guest) {
                this.guestClient = TuplesKt.to(client, id);
            } else {
                this.userClient = TuplesKt.to(client, id);
            }
            client.on(SplitEvent.SDK_READY, new SplitEventTask() { // from class: com.moneyfarm.core.facilities.implementations.SplitIOFacility$initClient$2$2$1
                @Override // io.split.android.client.events.SplitEventTask
                public void onPostExecutionView(SplitClient client2) {
                    super.onPostExecutionView(client2);
                    SplitIOFacility.initClient$lambda$7$callOnComplete(objectRef);
                }
            });
            client.on(SplitEvent.SDK_READY_TIMED_OUT, new SplitEventTask() { // from class: com.moneyfarm.core.facilities.implementations.SplitIOFacility$initClient$2$2$2
                @Override // io.split.android.client.events.SplitEventTask
                public void onPostExecutionView(SplitClient client2) {
                    super.onPostExecutionView(client2);
                    SplitIOFacility.initClient$lambda$7$callOnComplete(objectRef);
                }
            });
            if (client.isReady()) {
                initClient$lambda$7$callOnComplete(objectRef);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initClient$lambda$7$callOnComplete(Ref.ObjectRef<Function0<Unit>> objectRef) {
        Function0<Unit> function0 = objectRef.element;
        if (function0 != null) {
            objectRef.element = null;
            function0.invoke();
        }
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public void setUser(UserEntity user, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        String externalId = user.getExternalId();
        if (externalId != null) {
            Pair<? extends SplitClient, String> pair = this.userClient;
            if (!Intrinsics.areEqual(pair != null ? pair.getSecond() : null, externalId)) {
                reset();
                this.platform = user.getPlatform().name();
                this.partner = isNotAttached.getPartner();
                this.segment = user.getSegment();
                PackageType customerPackage = user.getCustomerPackage().getCustomerPackage();
                if (customerPackage == PackageType.Undefined) {
                    customerPackage = null;
                }
                this.wealthTier = customerPackage != null ? customerPackage.getKey() : null;
                initClient(externalId, false, onComplete);
                return;
            }
        }
        onComplete.invoke();
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public void setGuest(String guestId, PlatformEntity platform, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (guestId != null) {
            Pair<? extends SplitClient, String> pair = this.guestClient;
            if (!Intrinsics.areEqual(pair != null ? pair.getSecond() : null, guestId)) {
                this.platform = platform.name();
                initClient(guestId, true, onComplete);
                return;
            }
        }
        onComplete.invoke();
    }

    @Override // com.moneyfarm.core.facilities.featureproviding.IFeatureProvider
    public void reset() {
        SplitClient first;
        Pair<? extends SplitClient, String> pair = this.userClient;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.destroy();
        }
        this.userClient = null;
        this.segment = "unknown";
        this.wealthTier = null;
    }
}
