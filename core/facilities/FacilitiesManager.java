package com.moneyfarm.core.facilities;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bandyer.android_sdk.client.BandyerSDKInstance;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.moneyfarm.MfApplication;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.implementations.BandyerFacility;
import com.moneyfarm.core.facilities.implementations.FcmFacility;
import com.moneyfarm.core.facilities.implementations.FirebaseFacility;
import com.moneyfarm.core.facilities.implementations.RudderstackFacility;
import com.moneyfarm.core.facilities.implementations.SalesforceMarketingCloudFacility;
import com.moneyfarm.core.facilities.implementations.SalesforceMessagingFacility;
import com.moneyfarm.core.facilities.implementations.ScreebFacility;
import com.moneyfarm.core.facilities.implementations.SentryFacility;
import com.moneyfarm.core.facilities.implementations.SplitIOFacility;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.utils.FirebaseRemoteConfigUtil;
import com.moneyfarm.core.utils.PreferencesManager;
import io.sentry.Session;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FacilitiesManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/facilities/FacilitiesManager;", "", "<init>", "()V", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FacilitiesManager {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FacilitiesManager.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/core/facilities/FacilitiesManager$Companion;", "", "<init>", "()V", Session.JsonKeys.INIT, "", App.TYPE, "Lcom/moneyfarm/MfApplication;", "sfMessagingManager", "Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "bandyerSdkInstance", "Lcom/bandyer/android_sdk/client/BandyerSDKInstance;", "firebaseRemoteConfigUtil", "Lcom/moneyfarm/core/utils/FirebaseRemoteConfigUtil;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void init(MfApplication app2, SalesForceMessagingManager sfMessagingManager, Datamanager dataManager, PreferencesManager preferencesManager, BandyerSDKInstance bandyerSdkInstance, FirebaseRemoteConfigUtil firebaseRemoteConfigUtil) {
            Intrinsics.checkNotNullParameter(app2, "app");
            Intrinsics.checkNotNullParameter(sfMessagingManager, "sfMessagingManager");
            Intrinsics.checkNotNullParameter(dataManager, "dataManager");
            Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
            Intrinsics.checkNotNullParameter(bandyerSdkInstance, "bandyerSdkInstance");
            Intrinsics.checkNotNullParameter(firebaseRemoteConfigUtil, "firebaseRemoteConfigUtil");
            MfApplication mfApplication = app2;
            FirebaseApp.initializeApp(mfApplication);
            Trackers.INSTANCE.clear();
            FeatureProviders.INSTANCE.clear();
            Trackers.INSTANCE.add(new FirebaseFacility());
            Trackers.INSTANCE.add(new SentryFacility(app2));
            Trackers.Companion companion = Trackers.INSTANCE;
            FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
            Intrinsics.checkNotNullExpressionValue(firebaseMessaging, "getInstance(...)");
            companion.add(new FcmFacility(firebaseMessaging, preferencesManager, dataManager));
            MfApplication mfApplication2 = app2;
            Trackers.INSTANCE.add(new RudderstackFacility(mfApplication2, preferencesManager));
            Trackers.INSTANCE.add(new SalesforceMarketingCloudFacility(mfApplication2, null, null, 6, null));
            Trackers.Companion companion2 = Trackers.INSTANCE;
            FirebaseMessaging firebaseMessaging2 = FirebaseMessaging.getInstance();
            Intrinsics.checkNotNullExpressionValue(firebaseMessaging2, "getInstance(...)");
            companion2.add(new SalesforceMessagingFacility(mfApplication2, firebaseMessaging2, sfMessagingManager));
            Trackers.INSTANCE.add(new BandyerFacility(mfApplication2, dataManager, bandyerSdkInstance));
            Trackers.INSTANCE.add(new ScreebFacility(mfApplication));
            FeatureProviders.INSTANCE.add(new SplitIOFacility(mfApplication2));
            firebaseRemoteConfigUtil.init();
            FeatureProviders.Companion.setGuest$default(FeatureProviders.INSTANCE, preferencesManager.getGuestId(), dataManager.getPlatformEntity(), null, 4, null);
        }
    }
}
