package com.moneyfarm.core.facilities.implementations;

import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* compiled from: FcmFacility.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0018\u0010%\u001a\u00020\u000b2\u000e\u0010&\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(H\u0016J\u0010\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u000bH\u0016J\u0012\u0010-\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010.H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/FcmFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", "firebaseMessaging", "Lcom/google/firebase/messaging/FirebaseMessaging;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/Datamanager;)V", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "getCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FcmFacility implements ITracker {
    public static final String FCM_FACILITY_TAG = "FcmFacility";
    private final Datamanager dataManager;
    private final FirebaseMessaging firebaseMessaging;
    private final PreferencesManager preferencesManager;
    public static final int $stable = 8;

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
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

    public FcmFacility(FirebaseMessaging firebaseMessaging, PreferencesManager preferencesManager, Datamanager dataManager) {
        Intrinsics.checkNotNullParameter(firebaseMessaging, "firebaseMessaging");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.firebaseMessaging = firebaseMessaging;
        this.preferencesManager = preferencesManager;
        this.dataManager = dataManager;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(UserEntity user, boolean isNew) {
        final CoroutineScope coroutineScope = getCoroutineScope();
        this.firebaseMessaging.getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.core.facilities.implementations.FcmFacility$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                FcmFacility.trackUser$lambda$1(CoroutineScope.this, this, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackUser$lambda$1(CoroutineScope coroutineScope, FcmFacility fcmFacility, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FcmFacility$trackUser$1$1$1(fcmFacility, (String) task.getResult(), null), 3, null);
        } else {
            Log.e(FCM_FACILITY_TAG, "Error due FCM token generation", task.getException());
        }
    }

    private final CoroutineScope getCoroutineScope() {
        CompletableJob Job$default;
        Job$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(Job$default).plus(new FcmFacility$getCoroutineScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE)));
    }
}
