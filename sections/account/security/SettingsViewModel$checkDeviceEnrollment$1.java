package com.moneyfarm.sections.account.security;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.auth0.android.guardian.sdk.Enrollment;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$checkDeviceEnrollment$1", f = "SettingsViewModel.kt", i = {}, l = {b.k}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SettingsViewModel$checkDeviceEnrollment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $notifyCurrentStatus;
    Object L$0;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$checkDeviceEnrollment$1(boolean z, SettingsViewModel settingsViewModel, Continuation<? super SettingsViewModel$checkDeviceEnrollment$1> continuation) {
        super(2, continuation);
        this.$notifyCurrentStatus = z;
        this.this$0 = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$checkDeviceEnrollment$1(this.$notifyCurrentStatus, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$checkDeviceEnrollment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        SettingsViewModel.MfaStatus mfaStatus;
        LiveDataResult errorException;
        EnrollmentManager enrollmentManager;
        SettingsViewModel.MfaStatus.UserNotEnrolled userEnrolled;
        EnrollmentManager enrollmentManager2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Enrollment enrollment = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$notifyCurrentStatus) {
                mutableLiveData4 = this.this$0.mMfaEnrollmentStatusLiveData;
                mfaStatus = this.this$0.mCurrentMfaEnrollmentStatus;
                mutableLiveData4.setValue(new LiveDataResult.Success(mfaStatus));
            }
            mutableLiveData = this.this$0.mMfaEnrollmentStatusLiveData;
            mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableLiveData2 = this.this$0.mMfaEnrollmentStatusLiveData;
            this.L$0 = mutableLiveData2;
            this.label = 1;
            Object mFAEnrollments = this.this$0.getDataManager().getMFAEnrollments(this);
            if (mFAEnrollments == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData3 = mutableLiveData2;
            obj = mFAEnrollments;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData3 = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
            List<AuthEnrollment> list = this.this$0.setupEnrollments((List) ((ApiResult.Success) apiResult).getValue());
            enrollmentManager = this.this$0.enrollmentManager;
            Enrollment enrollmentData = enrollmentManager.getEnrollmentData();
            if (enrollmentData != null) {
                SettingsViewModel settingsViewModel = this.this$0;
                List<AuthEnrollment> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        String id = ((AuthEnrollment) it.next()).getId();
                        String id2 = enrollmentData.getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        if (StringsKt.contains$default((CharSequence) id, (CharSequence) id2, false, 2, (Object) null)) {
                            enrollment = enrollmentData;
                            break;
                        }
                    }
                }
                enrollmentManager2 = settingsViewModel.enrollmentManager;
                enrollmentManager2.removeEnrollmentData();
            }
            if (enrollment != null) {
                String id3 = enrollment.getId();
                Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                userEnrolled = new SettingsViewModel.MfaStatus.UserAndDeviceEnrolled(id3, list);
            } else {
                userEnrolled = !list.isEmpty() ? new SettingsViewModel.MfaStatus.UserEnrolled(list) : SettingsViewModel.MfaStatus.UserNotEnrolled.INSTANCE;
            }
            this.this$0.mCurrentMfaEnrollmentStatus = userEnrolled;
            errorException = new LiveDataResult.Success(userEnrolled);
        } else {
            if (!(apiResult instanceof ApiResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            errorException = new LiveDataResult.ErrorException(new IllegalStateException("An error occurred fetching the MFA enrollments"));
        }
        mutableLiveData3.setValue(errorException);
        return Unit.INSTANCE;
    }
}
