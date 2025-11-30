package com.moneyfarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.disk.DiskLruCache;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.moneyfarm.core.push.PlatformPushNotificationManager;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.sections.mfa.MFAManager;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: FcmMessagingHandlerService.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/FcmMessagingHandlerService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "sfManager", "Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "getSfManager", "()Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "sfManager$delegate", "Lkotlin/Lazy;", "mfaManager", "Lcom/moneyfarm/sections/mfa/MFAManager;", "getMfaManager", "()Lcom/moneyfarm/sections/mfa/MFAManager;", "mfaManager$delegate", "mfNotificationManager", "Lcom/moneyfarm/core/push/PlatformPushNotificationManager;", "getMfNotificationManager", "()Lcom/moneyfarm/core/push/PlatformPushNotificationManager;", "mfNotificationManager$delegate", "handleIntent", "", "intent", "Landroid/content/Intent;", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "newToken", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class FcmMessagingHandlerService extends FirebaseMessagingService implements KoinComponent {
    public static final int $stable = 8;

    /* renamed from: mfNotificationManager$delegate, reason: from kotlin metadata */
    private final Lazy mfNotificationManager;

    /* renamed from: mfaManager$delegate, reason: from kotlin metadata */
    private final Lazy mfaManager;

    /* renamed from: sfManager$delegate, reason: from kotlin metadata */
    private final Lazy sfManager;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FcmMessagingHandlerService() {
        final FcmMessagingHandlerService fcmMessagingHandlerService = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.sfManager = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<SalesForceMessagingManager>() { // from class: com.moneyfarm.FcmMessagingHandlerService$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SalesForceMessagingManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SalesForceMessagingManager.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode defaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.mfaManager = LazyKt.lazy(defaultLazyMode2, (Function0) new Function0<MFAManager>() { // from class: com.moneyfarm.FcmMessagingHandlerService$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.sections.mfa.MFAManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final MFAManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = objArr2;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(MFAManager.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode defaultLazyMode3 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.mfNotificationManager = LazyKt.lazy(defaultLazyMode3, (Function0) new Function0<PlatformPushNotificationManager>() { // from class: com.moneyfarm.FcmMessagingHandlerService$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.push.PlatformPushNotificationManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PlatformPushNotificationManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = objArr4;
                Function0<? extends ParametersHolder> function0 = objArr5;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(PlatformPushNotificationManager.class), qualifier2, function0);
            }
        });
    }

    private final SalesForceMessagingManager getSfManager() {
        return (SalesForceMessagingManager) this.sfManager.getValue();
    }

    private final MFAManager getMfaManager() {
        return (MFAManager) this.mfaManager.getValue();
    }

    private final PlatformPushNotificationManager getMfNotificationManager() {
        return (PlatformPushNotificationManager) this.mfNotificationManager.getValue();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if ((!extras.containsKey(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION) && !extras.containsKey("gcm.notification.e")) || extras.containsKey("conversation_id")) {
                extras = null;
            }
            if (extras != null) {
                intent.putExtra(PlatformPushNotificationManager.MF_PUSH_MARKER_EXTRA, DiskLruCache.VERSION);
                intent.removeExtra(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION);
                intent.removeExtra("gcm.notification.e");
            }
        }
        super.handleIntent(intent);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(final RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        if (PushMessageManager.isMarketingCloudPush(remoteMessage)) {
            MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.FcmMessagingHandlerService$$ExternalSyntheticLambda1
                @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
                public final void ready(MarketingCloudSdk marketingCloudSdk) {
                    FcmMessagingHandlerService.onMessageReceived$lambda$3(RemoteMessage.this, marketingCloudSdk);
                }
            });
            return;
        }
        Map<String, String> data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if (data.isEmpty()) {
            return;
        }
        if (getMfNotificationManager().isPlatformPush(remoteMessage)) {
            getMfNotificationManager().showPushNotification(this, remoteMessage);
            return;
        }
        if (getMfaManager().handleNotification(remoteMessage) != null) {
            getMfaManager().showNotification(this);
            return;
        }
        SalesForceMessagingManager sfManager = getSfManager();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        sfManager.onMessageReceived(applicationContext, remoteMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageReceived$lambda$3(RemoteMessage remoteMessage, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        sdk.getPushMessageManager().handleMessage(remoteMessage);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(final String newToken) {
        Intrinsics.checkNotNullParameter(newToken, "newToken");
        super.onNewToken(newToken);
        MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.FcmMessagingHandlerService$$ExternalSyntheticLambda0
            @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
            public final void ready(MarketingCloudSdk marketingCloudSdk) {
                FcmMessagingHandlerService.onNewToken$lambda$4(newToken, marketingCloudSdk);
            }
        });
        SalesForceMessagingManager sfManager = getSfManager();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        sfManager.updatePushNotificationToken(applicationContext, newToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewToken$lambda$4(String str, MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        sdk.getPushMessageManager().setPushToken(str);
    }
}
