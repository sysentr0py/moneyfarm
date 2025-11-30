package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.bandyer.android_sdk.chat.ChatException;
import com.bandyer.android_sdk.chat.ChatModule;
import com.bandyer.android_sdk.chat.ChatUIObserver;
import com.bandyer.android_sdk.client.BandyerSDKConfiguration;
import com.bandyer.android_sdk.client.BandyerSDKInstance;
import com.bandyer.android_sdk.client.BandyerSDKNotificationListeners;
import com.bandyer.android_sdk.client.BandyerSDKToolsConfiguration;
import com.bandyer.android_sdk.client.OnConnectionErrorListener;
import com.bandyer.android_sdk.client.Session;
import com.bandyer.android_sdk.client.SessionObserver;
import com.bandyer.android_sdk.exceptions.BandyerUnhandledExceptionBroadcastReceiver;
import com.bandyer.android_sdk.intent.call.Call;
import com.bandyer.android_sdk.intent.call.ConfigurableCall;
import com.bandyer.android_sdk.intent.call.IncomingCall;
import com.bandyer.android_sdk.intent.chat.Chat;
import com.bandyer.android_sdk.module.BandyerModule;
import com.bandyer.android_sdk.module.BandyerModuleObserver;
import com.bandyer.android_sdk.module.BandyerModuleStatus;
import com.bandyer.android_sdk.notification.FormatContext;
import com.bandyer.android_sdk.tool_configuration.call.CustomCallConfiguration;
import com.bandyer.android_sdk.tool_configuration.screen_share.CustomScreenShareConfiguration;
import com.bandyer.android_sdk.usb_camera.CallException;
import com.bandyer.android_sdk.usb_camera.CallModule;
import com.bandyer.android_sdk.usb_camera.CallUIObserver;
import com.bandyer.android_sdk.usb_camera.model.CallInfo;
import com.bandyer.android_sdk.usb_camera.notification.CallEventBroadcastReceiver;
import com.bandyer.android_sdk.usb_camera.notification.CallNotificationListener;
import com.bandyer.android_sdk.usb_camera.notification.CallNotificationStyle;
import com.bandyer.android_sdk.usb_camera.notification.CallNotificationType;
import com.bandyer.android_sdk.utils.provider.UserDetails;
import com.bandyer.android_sdk.utils.provider.UserDetailsFormatter;
import com.kaleyra.collaboration_suite_networking.Environment;
import com.kaleyra.collaboration_suite_networking.Region;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.implementations.BandyerFacility;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.publicApi.VideoCallParams;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import com.moneyfarm.utils.MfTimeUtil;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BandyerFacility.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u0003678B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J:\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010)\u001a\u00020\u00152\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020\u00152\b\u0010*\u001a\u0004\u0018\u00010-H\u0016J\u0018\u0010.\u001a\u00020\u00152\u000e\u0010/\u001a\n\u0018\u000100j\u0004\u0018\u0001`1H\u0016J\u0010\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00069"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/BandyerFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "bandyerSDKInstance", "Lcom/bandyer/android_sdk/client/BandyerSDKInstance;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/core/Datamanager;Lcom/bandyer/android_sdk/client/BandyerSDKInstance;)V", "isExpired", "", "Lcom/moneyfarm/data/publicApi/VideoCallParams;", "mCachedParams", "getMCachedParams$annotations", "()V", "getMCachedParams", "()Lcom/moneyfarm/data/publicApi/VideoCallParams;", "setMCachedParams", "(Lcom/moneyfarm/data/publicApi/VideoCallParams;)V", "trackUser", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "trackScreen", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "Companion", "BandyerCallEventBroadcastReceiver", "BandyerExceptionReceiver", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BandyerFacility implements ITracker {
    private static final String TAG = "BandyerFacility";
    private static final Environment mEnvironment;
    private final Application application;
    private final BandyerSDKInstance bandyerSDKInstance;
    private final Datamanager datamanager;
    private VideoCallParams mCachedParams;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ void getMCachedParams$annotations() {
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

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
    }

    public BandyerFacility(Application application, Datamanager datamanager, BandyerSDKInstance bandyerSDKInstance) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(bandyerSDKInstance, "bandyerSDKInstance");
        this.application = application;
        this.datamanager = datamanager;
        this.bandyerSDKInstance = bandyerSDKInstance;
        Companion companion = INSTANCE;
        Companion.log$default(companion, "init { ... }", 0, 2, null);
        Companion.log$default(companion, "https://sandbox.bandyer.com/connect/direct-rest-call-handler/fd4ad3491dfc2d090d95dc5e55", 0, 2, null);
        Companion.log$default(companion, "bandyerSDKInstance.configure( ... )", 0, 2, null);
        BandyerSDKConfiguration.Builder builder = new BandyerSDKConfiguration.Builder(BuildConfig.Bandyer_AppId, mEnvironment, Region.Eu.INSTANCE);
        builder.notificationListeners(new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BandyerFacility.lambda$1$lambda$0(BandyerFacility.this, (BandyerSDKNotificationListeners.Builder) obj);
            }
        });
        bandyerSDKInstance.configure(builder.tools(new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$3;
                _init_$lambda$3 = BandyerFacility._init_$lambda$3((BandyerSDKToolsConfiguration.Builder) obj);
                return _init_$lambda$3;
            }
        }).build());
        Companion.log$default(companion, "bandyerSDKInstance.addModuleObserver( ... )", 0, 2, null);
        bandyerSDKInstance.addModuleObserver(new BandyerModuleObserver() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility.3
            @Override // com.bandyer.android_sdk.module.BandyerModuleObserver
            public void onModuleReady(BandyerModule module) {
                Intrinsics.checkNotNullParameter(module, "module");
                if (module instanceof ChatModule) {
                    Companion.log$default(BandyerFacility.INSTANCE, "ChatModule ready! It is now possible to start a chat.", 0, 2, null);
                } else if (module instanceof CallModule) {
                    Companion.log$default(BandyerFacility.INSTANCE, "CallModule ready! It is now possible to start a call.", 0, 2, null);
                }
            }

            @Override // com.bandyer.android_sdk.module.BandyerModuleObserver
            public void onModulePaused(BandyerModule module) {
                Intrinsics.checkNotNullParameter(module, "module");
                Companion.log$default(BandyerFacility.INSTANCE, "onModulePaused -> module: " + module.getName(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.module.BandyerModuleObserver
            public void onModuleFailed(BandyerModule module, Throwable throwable) {
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Companion.log$default(BandyerFacility.INSTANCE, "onModuleFailed -> module: " + module.getName() + ", error: " + throwable.getMessage(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.module.BandyerModuleObserver
            public void onModuleStatusChanged(BandyerModule module, BandyerModuleStatus moduleStatus) {
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(moduleStatus, "moduleStatus");
                Companion.log$default(BandyerFacility.INSTANCE, "onModuleStatusChanged -> module: " + module.getName() + ", status: " + moduleStatus, 0, 2, null);
            }
        });
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    /* compiled from: BandyerFacility.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/BandyerFacility$Companion;", "", "<init>", "()V", "TAG", "", "mEnvironment", "Lcom/kaleyra/collaboration_suite_networking/Environment;", "log", "", NotificationCompat.CATEGORY_MESSAGE, "level", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void log$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 3;
            }
            companion.log(str, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void log(String msg, int level) {
            if (Intrinsics.areEqual(BandyerFacility.mEnvironment, Environment.Sandbox.INSTANCE)) {
                if (level == 2) {
                    Log.v(BandyerFacility.TAG, msg);
                    return;
                }
                if (level == 3) {
                    Log.d(BandyerFacility.TAG, msg);
                    return;
                }
                if (level == 4) {
                    Log.i(BandyerFacility.TAG, msg);
                    return;
                }
                if (level == 5) {
                    Log.w(BandyerFacility.TAG, msg);
                } else {
                    if (level == 6) {
                        Log.e(BandyerFacility.TAG, msg);
                        return;
                    }
                    throw new IllegalArgumentException("Log level is not valid (" + level + ")");
                }
            }
        }
    }

    static {
        mEnvironment = DevelopmentToolsKt.isFlavor(Flavor.PlayStore) ? Environment.Production.INSTANCE : Environment.Sandbox.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isExpired(VideoCallParams videoCallParams) {
        Date dateWithServerTimeStamp = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(videoCallParams.getExpiresAt());
        return (dateWithServerTimeStamp != null ? dateWithServerTimeStamp.getTime() : 0L) <= System.currentTimeMillis();
    }

    public final VideoCallParams getMCachedParams() {
        return this.mCachedParams;
    }

    public final void setMCachedParams(VideoCallParams videoCallParams) {
        this.mCachedParams = videoCallParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$1$lambda$0(final BandyerFacility bandyerFacility, BandyerSDKNotificationListeners.Builder notificationListeners) {
        Intrinsics.checkNotNullParameter(notificationListeners, "$this$notificationListeners");
        notificationListeners.setCallNotificationListener(new CallNotificationListener() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$1$2$1
            @Override // com.bandyer.android_sdk.usb_camera.notification.CallNotificationListener
            public void onCreateNotification(CallInfo callInfo, CallNotificationType type, CallNotificationStyle notificationStyle) {
                Intrinsics.checkNotNullParameter(callInfo, "callInfo");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(notificationStyle, "notificationStyle");
            }

            @Override // com.bandyer.android_sdk.usb_camera.notification.CallNotificationListener
            public void onIncomingCall(IncomingCall call, boolean isDnd, boolean isScreenLocked) {
                Application application;
                Application application2;
                Intrinsics.checkNotNullParameter(call, "call");
                if (!isDnd || isScreenLocked) {
                    application = BandyerFacility.this.application;
                    call.show(application);
                } else {
                    IncomingCall asNotification = call.asNotification();
                    application2 = BandyerFacility.this.application;
                    asNotification.show(application2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(BandyerSDKToolsConfiguration.Builder tools) {
        Intrinsics.checkNotNullParameter(tools, "$this$tools");
        tools.withCall(new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BandyerFacility.lambda$3$lambda$2((ConfigurableCall) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda$3$lambda$2(ConfigurableCall withCall) {
        Intrinsics.checkNotNullParameter(withCall, "$this$withCall");
        withCall.setCallConfiguration(new CustomCallConfiguration(new CustomCallConfiguration.CustomCapabilitySet(withCall.getCallConfiguration().getCapabilitySet().getChat(), withCall.getCallConfiguration().getCapabilitySet().getFileShare(), new CustomScreenShareConfiguration(new CustomScreenShareConfiguration.CapabilitySet(), new CustomScreenShareConfiguration.Options(1)), withCall.getCallConfiguration().getCapabilitySet().getWhiteboard()), withCall.getCallConfiguration().getOptionSet()));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(final UserEntity user, boolean isNew) {
        Job launch$default;
        if (user != null && this.mCachedParams == null) {
            Companion.log$default(INSTANCE, "trackUser: " + user.getExternalId(), 0, 2, null);
            launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new BandyerFacility$trackUser$1(this, null), 3, null);
            launch$default.invokeOnCompletion(new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit trackUser$lambda$8;
                    trackUser$lambda$8 = BandyerFacility.trackUser$lambda$8(BandyerFacility.this, user, (Throwable) obj);
                    return trackUser$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object trackUser$fetchVideoCallParams(BandyerFacility bandyerFacility, Continuation<? super VideoCallParams> continuation) {
        BandyerFacility$trackUser$fetchVideoCallParams$1 bandyerFacility$trackUser$fetchVideoCallParams$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof BandyerFacility$trackUser$fetchVideoCallParams$1) {
            bandyerFacility$trackUser$fetchVideoCallParams$1 = (BandyerFacility$trackUser$fetchVideoCallParams$1) continuation;
            if ((bandyerFacility$trackUser$fetchVideoCallParams$1.label & Integer.MIN_VALUE) != 0) {
                bandyerFacility$trackUser$fetchVideoCallParams$1.label -= Integer.MIN_VALUE;
                Object obj = bandyerFacility$trackUser$fetchVideoCallParams$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bandyerFacility$trackUser$fetchVideoCallParams$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Datamanager datamanager = bandyerFacility.datamanager;
                    bandyerFacility$trackUser$fetchVideoCallParams$1.L$0 = SpillingKt.nullOutSpilledVariable(bandyerFacility);
                    bandyerFacility$trackUser$fetchVideoCallParams$1.label = 1;
                    obj = datamanager.videoCallParams(bandyerFacility$trackUser$fetchVideoCallParams$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    return (VideoCallParams) ((ApiResult.Success) apiResult).getValue();
                }
                if (apiResult instanceof ApiResult.Error) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        bandyerFacility$trackUser$fetchVideoCallParams$1 = new BandyerFacility$trackUser$fetchVideoCallParams$1(continuation);
        Object obj2 = bandyerFacility$trackUser$fetchVideoCallParams$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bandyerFacility$trackUser$fetchVideoCallParams$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackUser$lambda$8(BandyerFacility bandyerFacility, UserEntity userEntity, Throwable th) {
        VideoCallParams videoCallParams = bandyerFacility.mCachedParams;
        if (videoCallParams == null) {
            return Unit.INSTANCE;
        }
        Companion companion = INSTANCE;
        Companion.log$default(companion, "bandyerSDKInstance.callModule?.apply{ ... }", 0, 2, null);
        CallModule callModule = bandyerFacility.bandyerSDKInstance.getCallModule();
        if (callModule != null) {
            Companion.log$default(companion, "CallModule is initialized", 0, 2, null);
            callModule.addCallUIObserver(new CallUIObserver() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$1$1
                @Override // com.bandyer.android_sdk.usb_camera.CallUIObserver
                public void onActivityStarted(Call call, WeakReference<AppCompatActivity> activity) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    BandyerFacility.Companion companion2 = BandyerFacility.INSTANCE;
                    String caller = call.getCallInfo().getCaller();
                    Iterable<String> callees = call.getCallInfo().getCallees();
                    BandyerFacility.Companion.log$default(companion2, "CallUIObserver.onActivityStarted -> caller: " + caller + ", callees: " + (callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null), 0, 2, null);
                }

                @Override // com.bandyer.android_sdk.usb_camera.CallUIObserver
                public void onActivityDestroyed(Call call, WeakReference<AppCompatActivity> activity) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    BandyerFacility.Companion companion2 = BandyerFacility.INSTANCE;
                    String caller = call.getCallInfo().getCaller();
                    Iterable<String> callees = call.getCallInfo().getCallees();
                    BandyerFacility.Companion.log$default(companion2, "CallUIObserver.onActivityDestroyed -> caller: " + caller + ", callees: " + (callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null), 0, 2, null);
                }

                @Override // com.bandyer.android_sdk.usb_camera.CallUIObserver
                public void onActivityError(Call call, WeakReference<AppCompatActivity> activity, CallException error) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(error, "error");
                    BandyerFacility.Companion companion2 = BandyerFacility.INSTANCE;
                    String caller = call.getCallInfo().getCaller();
                    Iterable<String> callees = call.getCallInfo().getCallees();
                    String joinToString$default = callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null;
                    BandyerFacility.Companion.log$default(companion2, "CallUIObserver.onActivityError -> caller: " + caller + ", callees: " + joinToString$default + ", exception: " + error.getMessage(), 0, 2, null);
                }
            });
        } else {
            Companion.log$default(companion, "CallModule is NOT initialized", 0, 2, null);
        }
        Companion.log$default(companion, "bandyerSDKInstance.chatModule?.apply{ ... }", 0, 2, null);
        ChatModule chatModule = bandyerFacility.bandyerSDKInstance.getChatModule();
        if (chatModule != null) {
            Companion.log$default(companion, "ChatModule is initialized", 0, 2, null);
            chatModule.addChatUIObserver(new ChatUIObserver() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$3$1
                @Override // com.bandyer.android_sdk.chat.ChatUIObserver
                public void onActivityStarted(Chat chat, WeakReference<AppCompatActivity> activity) {
                    Intrinsics.checkNotNullParameter(chat, "chat");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "ChatUIObserver.onActivityStarted -> author: " + chat.getChatInfo().getAuthor() + ", participants: " + CollectionsKt.joinToString$default(chat.getChatInfo().getParticipants(), ", ", null, null, 0, null, null, 62, null), 0, 2, null);
                }

                @Override // com.bandyer.android_sdk.chat.ChatUIObserver
                public void onActivityDestroyed(Chat chat, WeakReference<AppCompatActivity> activity) {
                    Intrinsics.checkNotNullParameter(chat, "chat");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "ChatUIObserver.onActivityDestroyed -> author: " + chat.getChatInfo().getAuthor() + ", participants: " + CollectionsKt.joinToString$default(chat.getChatInfo().getParticipants(), ", ", null, null, 0, null, null, 62, null), 0, 2, null);
                }

                @Override // com.bandyer.android_sdk.chat.ChatUIObserver
                public void onActivityError(Chat chat, WeakReference<AppCompatActivity> activity, ChatException error) {
                    Intrinsics.checkNotNullParameter(chat, "chat");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(error, "error");
                    BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "ChatUIObserver.onActivityError -> author: " + chat.getChatInfo().getAuthor() + ", participants: " + CollectionsKt.joinToString$default(chat.getChatInfo().getParticipants(), ", ", null, null, 0, null, null, 62, null) + ", exception: " + error.getMessage(), 0, 2, null);
                }
            });
        } else {
            Companion.log$default(companion, "ChatModule is NOT initialized", 0, 2, null);
        }
        Companion.log$default(companion, "bandyerSDKInstance.setUserDetailsProvider( ... )", 0, 2, null);
        bandyerFacility.bandyerSDKInstance.setUserDetailsProvider(new BandyerFacility$trackUser$2$5(videoCallParams, userEntity));
        Companion.log$default(companion, "bandyerSDKInstance.setUserDetailsFormatter( ... )", 0, 2, null);
        bandyerFacility.bandyerSDKInstance.setUserDetailsFormatter(new UserDetailsFormatter() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$6
            @Override // com.bandyer.android_sdk.utils.provider.UserDetailsFormatter
            public String format(UserDetails userDetails, FormatContext context) {
                Intrinsics.checkNotNullParameter(userDetails, "userDetails");
                Intrinsics.checkNotNullParameter(context, "context");
                String nickName = userDetails.getNickName();
                return nickName == null ? userDetails.getUserAlias() : nickName;
            }
        });
        BandyerFacility$trackUser$2$accessTokenProvider$1 bandyerFacility$trackUser$2$accessTokenProvider$1 = new BandyerFacility$trackUser$2$accessTokenProvider$1(videoCallParams, bandyerFacility);
        SessionObserver sessionObserver = new SessionObserver() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$sessionObserver$1
            @Override // com.bandyer.android_sdk.client.SessionObserver
            public void onSessionAuthenticating(Session session) {
                Intrinsics.checkNotNullParameter(session, "session");
                BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "onSessionAuthenticating -> user: " + session.getUserId(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.client.SessionObserver
            public void onSessionAuthenticated(Session session) {
                Intrinsics.checkNotNullParameter(session, "session");
                BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "onSessionAuthenticated -> user: " + session.getUserId(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.client.SessionObserver
            public void onSessionRefreshing(Session session) {
                Intrinsics.checkNotNullParameter(session, "session");
                BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "onSessionRefreshing -> user: " + session.getUserId(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.client.SessionObserver
            public void onSessionRefreshed(Session session) {
                Intrinsics.checkNotNullParameter(session, "session");
                BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "onSessionRefreshed -> user: " + session.getUserId(), 0, 2, null);
            }

            @Override // com.bandyer.android_sdk.client.SessionObserver
            public void onSessionError(Session session, Error error) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(error, "error");
                BandyerFacility.INSTANCE.log("onSessionError -> user: " + session.getUserId() + ", error: " + error.getMessage(), 6);
            }
        };
        Companion.log$default(companion, "bandyerSDKInstance.connect( ... )", 0, 2, null);
        bandyerFacility.bandyerSDKInstance.connect(new Session(videoCallParams.getBandyerId(), bandyerFacility$trackUser$2$accessTokenProvider$1, sessionObserver), new OnConnectionErrorListener() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$7
            @Override // com.bandyer.android_sdk.client.OnConnectionErrorListener
            public void onConnectionError(String errorReason) {
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                BandyerFacility.INSTANCE.log("onConnectionError -> error: " + errorReason, 6);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
        try {
            Companion.log$default(INSTANCE, "bandyerSDKInstance.disconnect()", 0, 2, null);
            this.bandyerSDKInstance.disconnect(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.mCachedParams = null;
    }

    /* compiled from: BandyerFacility.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/BandyerFacility$BandyerCallEventBroadcastReceiver;", "Lcom/bandyer/android_sdk/call/notification/CallEventBroadcastReceiver;", "<init>", "()V", "onCallCreated", "", NotificationCompat.CATEGORY_CALL, "Lcom/bandyer/android_sdk/intent/call/Call;", "onCallStarted", "onCallEnded", "onCallEndedWithError", "callException", "Lcom/bandyer/android_sdk/call/CallException;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BandyerCallEventBroadcastReceiver extends CallEventBroadcastReceiver {
        public static final int $stable = 8;

        @Override // com.bandyer.android_sdk.usb_camera.CallObserver
        public void onCallCreated(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            Companion companion = BandyerFacility.INSTANCE;
            String caller = call.getCallInfo().getCaller();
            Iterable<String> callees = call.getCallInfo().getCallees();
            Companion.log$default(companion, "onCallCreated -> caller: " + caller + ", callees: " + (callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null), 0, 2, null);
        }

        @Override // com.bandyer.android_sdk.usb_camera.CallObserver
        public void onCallStarted(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            Companion companion = BandyerFacility.INSTANCE;
            String caller = call.getCallInfo().getCaller();
            Iterable<String> callees = call.getCallInfo().getCallees();
            Companion.log$default(companion, "onCallStarted -> caller: " + caller + ", callees: " + (callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null), 0, 2, null);
        }

        @Override // com.bandyer.android_sdk.usb_camera.CallObserver
        public void onCallEnded(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            Companion companion = BandyerFacility.INSTANCE;
            String caller = call.getCallInfo().getCaller();
            Iterable<String> callees = call.getCallInfo().getCallees();
            Companion.log$default(companion, "onCallEnded -> caller: " + caller + ", callees: " + (callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null), 0, 2, null);
        }

        @Override // com.bandyer.android_sdk.usb_camera.CallObserver
        public void onCallEndedWithError(Call call, CallException callException) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(callException, "callException");
            Companion companion = BandyerFacility.INSTANCE;
            String caller = call.getCallInfo().getCaller();
            Iterable<String> callees = call.getCallInfo().getCallees();
            String joinToString$default = callees != null ? CollectionsKt.joinToString$default(callees, ", ", null, null, 0, null, null, 62, null) : null;
            Companion.log$default(companion, "onCallEndedWithError -> caller: " + caller + ", callees: " + joinToString$default + ", exception: " + callException.getMessage(), 0, 2, null);
        }
    }

    /* compiled from: BandyerFacility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/BandyerFacility$BandyerExceptionReceiver;", "Lcom/bandyer/android_sdk/exceptions/BandyerUnhandledExceptionBroadcastReceiver;", "<init>", "()V", "onException", "", "e", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BandyerExceptionReceiver extends BandyerUnhandledExceptionBroadcastReceiver {
        public static final int $stable = 8;

        @Override // com.bandyer.android_sdk.exceptions.BandyerUnhandledExceptionBroadcastReceiver
        public void onException(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            Trackers.INSTANCE.trackException(new Exception(e));
        }
    }
}
