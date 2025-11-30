package com.moneyfarm.core.facilities.implementations;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.utils.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FcmFacility.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.facilities.implementations.FcmFacility$trackUser$1$1$1", f = "FcmFacility.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FcmFacility$trackUser$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $token;
    int label;
    final /* synthetic */ FcmFacility this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcmFacility$trackUser$1$1$1(FcmFacility fcmFacility, String str, Continuation<? super FcmFacility$trackUser$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fcmFacility;
        this.$token = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FcmFacility$trackUser$1$1$1(this.this$0, this.$token, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FcmFacility$trackUser$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Datamanager datamanager;
        PreferencesManager preferencesManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                datamanager = this.this$0.dataManager;
                preferencesManager = this.this$0.preferencesManager;
                String uniqueDeviceID = preferencesManager.getUniqueDeviceID();
                String str = this.$token;
                Intrinsics.checkNotNull(str);
                this.label = 1;
                obj = datamanager.putDeviceToken(str, uniqueDeviceID, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((ApiResult) obj) instanceof ApiResult.Success) {
                Log.i(FcmFacility.FCM_FACILITY_TAG, "FCM token registered correctly");
            } else {
                Boxing.boxInt(Log.e(FcmFacility.FCM_FACILITY_TAG, "Error due FCM token registration"));
            }
        } catch (Exception e) {
            Boxing.boxInt(Log.e(FcmFacility.FCM_FACILITY_TAG, "Error due FCM token registration", e));
        }
        return Unit.INSTANCE;
    }
}
