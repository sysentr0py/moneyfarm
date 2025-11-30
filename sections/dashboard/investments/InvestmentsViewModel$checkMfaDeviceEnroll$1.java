package com.moneyfarm.sections.dashboard.investments;

import android.app.Activity;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$checkMfaDeviceEnroll$1", f = "InvestmentsViewModel.kt", i = {}, l = {2108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$checkMfaDeviceEnroll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ ActivityResultLauncher<String> $requestPermissionLauncher;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$checkMfaDeviceEnroll$1(InvestmentsViewModel investmentsViewModel, Activity activity, ActivityResultLauncher<String> activityResultLauncher, Continuation<? super InvestmentsViewModel$checkMfaDeviceEnroll$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$activity = activity;
        this.$requestPermissionLauncher = activityResultLauncher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$checkMfaDeviceEnroll$1(this.this$0, this.$activity, this.$requestPermissionLauncher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$checkMfaDeviceEnroll$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Datamanager datamanager;
        Object mFAEnrollments;
        List list;
        PreferencesManager preferencesManager;
        Trackers trackers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            datamanager = this.this$0.dataManager;
            this.label = 1;
            mFAEnrollments = datamanager.getMFAEnrollments(this);
            if (mFAEnrollments == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mFAEnrollments = obj;
        }
        ApiResult.Success success = mFAEnrollments instanceof ApiResult.Success ? (ApiResult.Success) mFAEnrollments : null;
        if (success != null && (list = (List) success.getValue()) != null) {
            final InvestmentsViewModel investmentsViewModel = this.this$0;
            final Activity activity = this.$activity;
            final ActivityResultLauncher<String> activityResultLauncher = this.$requestPermissionLauncher;
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((AuthEnrollment) it.next()).getType() == AuthEnrollment.Type.PUSH) {
                        return Unit.INSTANCE;
                    }
                }
            }
            if (!FeatureProviders.INSTANCE.isEnabled(new Feature.DeviceEnrolment2fa())) {
                return Unit.INSTANCE;
            }
            preferencesManager = investmentsViewModel.preferencesManager;
            preferencesManager.setLastMfaDeviceEnrollPrompt();
            investmentsViewModel.showBottomSheet(new MfViewModel.BottomSheetUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14386getMfaConnectDeviceReminderAlertTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14383getMfaConnectDeviceReminderAlertCaptionJxLJQgU(), new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14384getMfaConnectDeviceReminderAlertConfirmJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$checkMfaDeviceEnroll$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InvestmentsViewModel$checkMfaDeviceEnroll$1.invokeSuspend$lambda$3$lambda$1(InvestmentsViewModel.this, activity, activityResultLauncher, view);
                }
            }, ButtonSimple.Style.Primary.INSTANCE), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14385getMfaConnectDeviceReminderAlertSkipJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$checkMfaDeviceEnroll$1$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InvestmentsViewModel$checkMfaDeviceEnroll$1.invokeSuspend$lambda$3$lambda$2(InvestmentsViewModel.this, view);
                }
            }, ButtonSimple.Style.Secondary.INSTANCE), 0, HugeIcons.INSTANCE.getIcon("smart-phone-01"), BottomSheetContent.Style.Info, null, 128, null));
            trackers = investmentsViewModel.trackers;
            trackers.trackEvent(new TrackableEvent.MfaEnrollmentReminderViewed());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$1(InvestmentsViewModel investmentsViewModel, Activity activity, ActivityResultLauncher activityResultLauncher, View view) {
        Trackers trackers;
        trackers = investmentsViewModel.trackers;
        trackers.trackEvent(new TrackableEvent.MfaEnrollmentReminderConfirmed());
        investmentsViewModel.onMfaDeviceEnroll(activity, activityResultLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$2(InvestmentsViewModel investmentsViewModel, View view) {
        Trackers trackers;
        trackers = investmentsViewModel.trackers;
        trackers.trackEvent(new TrackableEvent.MfaEnrollmentReminderSkipped());
    }
}
