package com.moneyfarm.core.salesforcemessaging;

import android.app.Application;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.RemoteMessage;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.MfActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.scopes.MainCoroutineScope;
import com.moneyfarm.core.utils.NotificationHelper;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import com.salesforce.android.smi.core.CoreClient;
import com.salesforce.android.smi.core.CoreConfiguration;
import com.salesforce.android.smi.core.PreChatValuesProvider;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import io.sentry.SentryBaseEvent;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SalesForceMessagingManager.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 92\u00020\u0001:\u00029:B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0007J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u000200J\u001a\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)03022\u0006\u0010*\u001a\u00020+J\u0016\u00104\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u00108\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006;"}, d2 = {"Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "", "userRepository", "Lcom/moneyfarm/domain/repository/UserRepository;", "notificationHelper", "Lcom/moneyfarm/core/utils/NotificationHelper;", "mainCoroutineScope", "Lcom/moneyfarm/core/scopes/MainCoroutineScope;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/UserRepository;Lcom/moneyfarm/core/utils/NotificationHelper;Lcom/moneyfarm/core/scopes/MainCoroutineScope;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "coreConfig", "Lcom/salesforce/android/smi/core/CoreConfiguration;", "getCoreConfig$annotations", "()V", "getCoreConfig", "()Lcom/salesforce/android/smi/core/CoreConfiguration;", "setCoreConfig", "(Lcom/salesforce/android/smi/core/CoreConfiguration;)V", "coreClient", "Lcom/salesforce/android/smi/core/CoreClient;", "getCoreClient$annotations", "getCoreClient", "()Lcom/salesforce/android/smi/core/CoreClient;", "setCoreClient", "(Lcom/salesforce/android/smi/core/CoreClient;)V", "conversationId", "Ljava/util/UUID;", "getConversationId$annotations", "getConversationId", "()Ljava/util/UUID;", "setConversationId", "(Ljava/util/UUID;)V", "developerName", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "isProd", "", "initialize", "", "context", "Landroid/content/Context;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "logout", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "openChat", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "updatePushNotificationToken", "token", "Companion", "ChatUnavailableException", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SalesForceMessagingManager {
    public static final int NOTIFICATION_ID = 3829;
    public static final String PRECHAT_FIELD_PLATFORM = "Platform";
    public static final String PRECHAT_FIELD_USER_ID = "UserId";
    public static final String PRECHAT_FIELD_USER_LEGACY_ID = "UserLegacyId";
    private UUID conversationId;
    private CoreClient coreClient;
    private CoreConfiguration coreConfig;
    private final MainCoroutineScope mainCoroutineScope;
    private final NotificationHelper notificationHelper;
    private final Trackers trackers;
    private final UserRepository userRepository;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SalesForceMessagingManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager$ChatUnavailableException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ChatUnavailableException extends Exception {
        public static final int $stable = 8;
    }

    /* compiled from: SalesForceMessagingManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getConversationId$annotations() {
    }

    public static /* synthetic */ void getCoreClient$annotations() {
    }

    public static /* synthetic */ void getCoreConfig$annotations() {
    }

    public SalesForceMessagingManager(UserRepository userRepository, NotificationHelper notificationHelper, MainCoroutineScope mainCoroutineScope, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        Intrinsics.checkNotNullParameter(mainCoroutineScope, "mainCoroutineScope");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userRepository = userRepository;
        this.notificationHelper = notificationHelper;
        this.mainCoroutineScope = mainCoroutineScope;
        this.trackers = trackers;
    }

    /* compiled from: SalesForceMessagingManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager$Companion;", "", "<init>", "()V", "PRECHAT_FIELD_USER_ID", "", "getPRECHAT_FIELD_USER_ID$annotations", "PRECHAT_FIELD_USER_LEGACY_ID", "getPRECHAT_FIELD_USER_LEGACY_ID$annotations", "PRECHAT_FIELD_PLATFORM", "getPRECHAT_FIELD_PLATFORM$annotations", "NOTIFICATION_ID", "", "getNOTIFICATION_ID$annotations", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNOTIFICATION_ID$annotations() {
        }

        public static /* synthetic */ void getPRECHAT_FIELD_PLATFORM$annotations() {
        }

        public static /* synthetic */ void getPRECHAT_FIELD_USER_ID$annotations() {
        }

        public static /* synthetic */ void getPRECHAT_FIELD_USER_LEGACY_ID$annotations() {
        }

        private Companion() {
        }
    }

    public final CoreConfiguration getCoreConfig() {
        return this.coreConfig;
    }

    public final void setCoreConfig(CoreConfiguration coreConfiguration) {
        this.coreConfig = coreConfiguration;
    }

    public final CoreClient getCoreClient() {
        return this.coreClient;
    }

    public final void setCoreClient(CoreClient coreClient) {
        this.coreClient = coreClient;
    }

    public final UUID getConversationId() {
        return this.conversationId;
    }

    public final void setConversationId(UUID uuid) {
        this.conversationId = uuid;
    }

    public final String developerName(PlatformEntity platform, boolean isProd) {
        String str;
        Intrinsics.checkNotNullParameter(platform, "platform");
        String str2 = isProd ? "PROD" : "TEST";
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            str = "UK";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "IT";
        }
        return "MFM_MOBILE_" + str2 + "_" + str;
    }

    public final void initialize(Context context, final UserEntity user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        CoreConfiguration coreConfiguration = this.coreConfig;
        if (coreConfiguration == null) {
            CoreConfiguration coreConfiguration2 = new CoreConfiguration(BuildConfig.SalesforceMessaging_Url, BuildConfig.SalesforceMessaging_OrganizationId, developerName(user.getPlatform(), DevelopmentToolsKt.isFlavor(Flavor.PlayStore)), true, (Map) null, 16, (DefaultConstructorMarker) null);
            this.coreConfig = coreConfiguration2;
            coreConfiguration = coreConfiguration2;
        }
        if (this.coreClient == null) {
            CoreClient create = CoreClient.INSTANCE.getFactory().create(context, coreConfiguration);
            create.registerUserVerificationProvider(new SalesForceMessagingManager$initialize$1$1$1(this));
            create.registerHiddenPreChatValuesProvider(new PreChatValuesProvider() { // from class: com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager$initialize$1$1$2

                /* compiled from: SalesForceMessagingManager.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes9.dex */
                public static final /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[PlatformEntity.values().length];
                        try {
                            iArr[PlatformEntity.GB.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[PlatformEntity.IT.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.salesforce.android.smi.core.PreChatValuesProvider
                public Object setValues(List<? extends PreChatField> list, Continuation<? super List<? extends PreChatField>> continuation) {
                    String str;
                    UserEntity userEntity = UserEntity.this;
                    for (PreChatField preChatField : list) {
                        String name = preChatField.getName();
                        int hashCode = name.hashCode();
                        if (hashCode != -1752163738) {
                            if (hashCode != 1126356943) {
                                if (hashCode == 1939328147 && name.equals(SalesForceMessagingManager.PRECHAT_FIELD_PLATFORM)) {
                                    int i = WhenMappings.$EnumSwitchMapping$0[userEntity.getPlatform().ordinal()];
                                    if (i == 1) {
                                        str = "GB";
                                    } else {
                                        if (i != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        str = "IT";
                                    }
                                    preChatField.setUserInput(str);
                                }
                            } else if (name.equals(SalesForceMessagingManager.PRECHAT_FIELD_USER_LEGACY_ID)) {
                                String externalId = userEntity.getExternalId();
                                if (externalId == null) {
                                    externalId = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                                }
                                preChatField.setUserInput(externalId);
                            }
                        } else if (name.equals(SalesForceMessagingManager.PRECHAT_FIELD_USER_ID)) {
                            preChatField.setUserInput(userEntity.getId());
                        }
                    }
                    return list;
                }
            });
            BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new SalesForceMessagingManager$initialize$1$1$3(create, this, null), 3, null);
            this.coreClient = create;
        }
    }

    public final void logout(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        CoreClient coreClient = this.coreClient;
        if (coreClient != null) {
            BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new SalesForceMessagingManager$logout$1$1(coreClient, null), 3, null);
        }
        BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new SalesForceMessagingManager$logout$2(application, null), 3, null);
        this.coreConfig = null;
        this.coreClient = null;
        this.conversationId = null;
    }

    public final Flow<Result<Unit>> openChat(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FlowKt.flow(new SalesForceMessagingManager$openChat$1(this, context, null));
    }

    public final void onMessageReceived(Context context, RemoteMessage remoteMessage) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        if (notification == null || (str = notification.getTitle()) == null) {
            str = "";
        }
        String str2 = str;
        RemoteMessage.Notification notification2 = remoteMessage.getNotification();
        String body = notification2 != null ? notification2.getBody() : null;
        Intent intent = new Intent(context, (Class<?>) MfActivity.class);
        intent.setData(Uri.parse(context.getString(R.string.schema_moneyfarm) + "://chat"));
        TaskStackBuilder create = TaskStackBuilder.create(context);
        create.addNextIntentWithParentStack(intent);
        PendingIntent pendingIntent = create.getPendingIntent(NOTIFICATION_ID, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntent, "run(...)");
        NotificationHelper.showNotification$default(this.notificationHelper, str2, body, pendingIntent, NOTIFICATION_ID, 0, 16, null);
    }

    public final void updatePushNotificationToken(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        BuildersKt__Builders_commonKt.launch$default(this.mainCoroutineScope.scope(), null, null, new SalesForceMessagingManager$updatePushNotificationToken$1(context, token, null), 3, null);
    }
}
