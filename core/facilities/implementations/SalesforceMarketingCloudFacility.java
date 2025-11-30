package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.MfActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.utils.TypefaceUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.rudderstack.android.sdk.core.MessageType;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.iam.InAppMessageManager;
import com.salesforce.marketingcloud.notifications.NotificationCustomizationOptions;
import com.salesforce.marketingcloud.notifications.NotificationManager;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.sfmcsdk.InitializationStatus;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkModuleConfig;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkReadyListener;
import com.salesforce.marketingcloud.sfmcsdk.components.identity.Identity;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: SalesforceMarketingCloudFacility.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ:\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010(\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0018\u0010+\u001a\u00020\u00142\u000e\u0010,\u001a\n\u0018\u00010-j\u0004\u0018\u0001`.H\u0016J\u0010\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u0014H\u0016J\u0012\u00103\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u000104H\u0016J\u0010\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u000207H\u0007J\u0010\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u000207H\u0007J\u0010\u00109\u001a\u00020\u00142\u0006\u00106\u001a\u000207H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u00078G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/SalesforceMarketingCloudFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "configBuilder", "Lcom/salesforce/marketingcloud/sfmcsdk/SFMCSdkModuleConfig$Builder;", "builder", "Lcom/salesforce/marketingcloud/MarketingCloudConfig$Builder;", "<init>", "(Landroid/app/Application;Lcom/salesforce/marketingcloud/sfmcsdk/SFMCSdkModuleConfig$Builder;Lcom/salesforce/marketingcloud/MarketingCloudConfig$Builder;)V", "getApplication", "()Landroid/app/Application;", "getConfigBuilder", "()Lcom/salesforce/marketingcloud/sfmcsdk/SFMCSdkModuleConfig$Builder;", "getBuilder", "()Lcom/salesforce/marketingcloud/MarketingCloudConfig$Builder;", "blockedMessage", "", "contactId", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "blockInAppMessages", "sdk", "Lcom/salesforce/marketingcloud/MarketingCloudSdk;", "allowInAppMessages", "showBlockedMessages", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SalesforceMarketingCloudFacility implements ITracker {
    public static final int $stable = 8;
    private final Application application;
    private String blockedMessage;
    private final MarketingCloudConfig.Builder builder;
    private final SFMCSdkModuleConfig.Builder configBuilder;
    private String contactId;

    /* compiled from: SalesforceMarketingCloudFacility.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackableScreen.values().length];
            try {
                iArr[TrackableScreen.Dashboard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackError(MfError error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackErrorMfErrorEntity(MfErrorEntity error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackException(Exception throwable) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackLog(int level, String text) {
    }

    public SalesforceMarketingCloudFacility(Application application, SFMCSdkModuleConfig.Builder configBuilder, MarketingCloudConfig.Builder builder) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.application = application;
        this.configBuilder = configBuilder;
        this.builder = builder;
        SFMCSdk.Companion companion = SFMCSdk.INSTANCE;
        Application application2 = application;
        builder.setApplicationId(BuildConfig.SalesforceMC_AppID);
        builder.setAccessToken(BuildConfig.SalesforceMC_AccessToken);
        builder.setSenderId(BuildConfig.SalesforceMC_SenderID);
        builder.setMarketingCloudServerUrl(BuildConfig.SalesforceMC_URL);
        builder.setMid(BuildConfig.SalesforceMC_MID);
        builder.setDelayRegistrationUntilContactKeyIsSet(true);
        builder.setAnalyticsEnabled(true);
        builder.setPiAnalyticsEnabled(true);
        builder.setInboxEnabled(true);
        builder.setNotificationCustomizationOptions(NotificationCustomizationOptions.create(new NotificationManager.NotificationBuilder() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda3
            @Override // com.salesforce.marketingcloud.notifications.NotificationManager.NotificationBuilder
            public final NotificationCompat.Builder setupNotificationBuilder(Context context, NotificationMessage notificationMessage) {
                return SalesforceMarketingCloudFacility.lambda$3$lambda$2$lambda$0(context, notificationMessage);
            }
        }));
        builder.setUrlHandler(new UrlHandler() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda4
            @Override // com.salesforce.marketingcloud.UrlHandler
            public final PendingIntent handleUrl(Context context, String str, String str2) {
                return SalesforceMarketingCloudFacility.lambda$3$lambda$2$lambda$1(context, str, str2);
            }
        });
        configBuilder.setPushModuleConfig(builder.build(application));
        Unit unit = Unit.INSTANCE;
        companion.configure(application2, configBuilder.build(), new Function1() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$5;
                _init_$lambda$5 = SalesforceMarketingCloudFacility._init_$lambda$5(SalesforceMarketingCloudFacility.this, (InitializationStatus) obj);
                return _init_$lambda$5;
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    public final Application getApplication() {
        return this.application;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SalesforceMarketingCloudFacility(Application application, SFMCSdkModuleConfig.Builder builder, MarketingCloudConfig.Builder builder2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, builder, builder2);
        builder = (i & 2) != 0 ? new SFMCSdkModuleConfig.Builder() : builder;
        if ((i & 4) != 0) {
            builder2 = MarketingCloudConfig.builder();
            Intrinsics.checkNotNullExpressionValue(builder2, "builder(...)");
        }
    }

    public final SFMCSdkModuleConfig.Builder getConfigBuilder() {
        return this.configBuilder;
    }

    public final MarketingCloudConfig.Builder getBuilder() {
        return this.builder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final NotificationCompat.Builder lambda$3$lambda$2$lambda$0(Context context, NotificationMessage notificationMessage) {
        Uri uri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        NotificationCompat.Builder defaultNotificationBuilder = NotificationManager.getDefaultNotificationBuilder(context, notificationMessage, NotificationManager.createDefaultNotificationChannel(context), R.drawable.ic_mf_push_notification);
        int nextInt = Random.INSTANCE.nextInt();
        Intent intent = new Intent(context, (Class<?>) MfActivity.class);
        try {
            uri = Uri.parse(notificationMessage.url);
        } catch (Exception unused) {
            uri = null;
        }
        return defaultNotificationBuilder.setContentIntent(NotificationManager.redirectIntentForAnalytics(context, PendingIntent.getActivity(context, nextInt, intent.setData(uri), 201326592), notificationMessage, true));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final PendingIntent lambda$3$lambda$2$lambda$1(Context context, String url, String str) {
        Uri uri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        int nextInt = Random.INSTANCE.nextInt();
        Intent intent = new Intent(context, (Class<?>) MfActivity.class);
        try {
            uri = Uri.parse(url);
        } catch (Exception unused) {
            uri = null;
        }
        return PendingIntent.getActivity(context, nextInt, intent.setData(uri), 201326592);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(final SalesforceMarketingCloudFacility salesforceMarketingCloudFacility, InitializationStatus initStatus) {
        Intrinsics.checkNotNullParameter(initStatus, "initStatus");
        Log.d("MarketingCloudSdk", "Status: " + initStatus.getStatus());
        if (initStatus.getStatus() == 1) {
            MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda0
                @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
                public final void ready(MarketingCloudSdk marketingCloudSdk) {
                    SalesforceMarketingCloudFacility.lambda$5$lambda$4(SalesforceMarketingCloudFacility.this, marketingCloudSdk);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$5$lambda$4(SalesforceMarketingCloudFacility salesforceMarketingCloudFacility, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        salesforceMarketingCloudFacility.blockInAppMessages(sdk);
        sdk.getInAppMessageManager().setTypeface(TypefaceUtils.INSTANCE.getTypeface(salesforceMarketingCloudFacility.application, com.moneyfarm.designSystem.R.font.font_family_inter_regular));
        sdk.getInAppMessageManager().setStatusBarColor(DSExtensionsKt.tokenToColor(salesforceMarketingCloudFacility.application, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular));
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(final TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda2
            @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
            public final void ready(MarketingCloudSdk marketingCloudSdk) {
                SalesforceMarketingCloudFacility.trackScreen$lambda$6(TrackableScreen.this, this, marketingCloudSdk);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackScreen$lambda$6(TrackableScreen trackableScreen, SalesforceMarketingCloudFacility salesforceMarketingCloudFacility, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        if (WhenMappings.$EnumSwitchMapping$0[trackableScreen.ordinal()] == 1) {
            salesforceMarketingCloudFacility.allowInAppMessages(sdk);
            salesforceMarketingCloudFacility.showBlockedMessages(sdk);
        } else {
            salesforceMarketingCloudFacility.blockInAppMessages(sdk);
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(final UserEntity user, final boolean isNew) {
        final String str = this.contactId;
        if (str == null) {
            Datamanager.INSTANCE.getUserNotificationsReference(new MfClientManager.MFCallback<Map<String, ? extends Object>>() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$trackUser$contactId$1$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(Map<String, ? extends Object> response) {
                    Object obj = response != null ? response.get("referenceId") : null;
                    String str2 = obj instanceof String ? (String) obj : null;
                    if (str2 != null) {
                        SalesforceMarketingCloudFacility salesforceMarketingCloudFacility = SalesforceMarketingCloudFacility.this;
                        UserEntity userEntity = user;
                        boolean z = isNew;
                        salesforceMarketingCloudFacility.contactId = str2;
                        salesforceMarketingCloudFacility.trackUser(userEntity, z);
                    }
                }
            });
        } else {
            SFMCSdk.INSTANCE.requestSdk(new SFMCSdkReadyListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda1
                @Override // com.salesforce.marketingcloud.sfmcsdk.SFMCSdkReadyListener
                public final void ready(SFMCSdk sFMCSdk) {
                    SalesforceMarketingCloudFacility.trackUser$lambda$8(str, sFMCSdk);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackUser$lambda$8(String str, SFMCSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Identity.setProfileId$default(sdk.getIdentity(), str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reset$lambda$9(SalesforceMarketingCloudFacility salesforceMarketingCloudFacility, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        salesforceMarketingCloudFacility.blockInAppMessages(sdk);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
        MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$$ExternalSyntheticLambda6
            @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
            public final void ready(MarketingCloudSdk marketingCloudSdk) {
                SalesforceMarketingCloudFacility.reset$lambda$9(SalesforceMarketingCloudFacility.this, marketingCloudSdk);
            }
        });
        this.contactId = null;
    }

    public final void blockInAppMessages(MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        sdk.getInAppMessageManager().setInAppMessageListener(new InAppMessageManager.EventListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$blockInAppMessages$1
            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public void didCloseMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public void didShowMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public boolean shouldShowMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                SalesforceMarketingCloudFacility.this.blockedMessage = message.id;
                return false;
            }
        });
    }

    public final void allowInAppMessages(MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        sdk.getInAppMessageManager().setInAppMessageListener(new InAppMessageManager.EventListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility$allowInAppMessages$1
            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public void didCloseMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public void didShowMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager.EventListener
            public boolean shouldShowMessage(InAppMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return true;
            }
        });
    }

    public final void showBlockedMessages(MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        String str = this.blockedMessage;
        if (str != null) {
            sdk.getInAppMessageManager().showMessage(str);
            this.blockedMessage = null;
        }
    }
}
