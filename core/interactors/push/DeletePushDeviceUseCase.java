package com.moneyfarm.core.interactors.push;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.implementations.FcmFacility;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.utils.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeletePushDeviceUseCase.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/push/DeletePushDeviceUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DeletePushDeviceUseCase extends AbsUseCase<Unit, Unit> {
    public static final int $stable = 8;
    private final Datamanager dataManager;
    private final PreferencesManager preferencesManager;

    public DeletePushDeviceUseCase(Datamanager dataManager, PreferencesManager preferencesManager) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        this.dataManager = dataManager;
        this.preferencesManager = preferencesManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.core.interactors.AbsUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Unit unit, Continuation<? super Unit> continuation) {
        DeletePushDeviceUseCase$execute$1 deletePushDeviceUseCase$execute$1;
        Object obj;
        int i;
        if (continuation instanceof DeletePushDeviceUseCase$execute$1) {
            deletePushDeviceUseCase$execute$1 = (DeletePushDeviceUseCase$execute$1) continuation;
            if ((deletePushDeviceUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                deletePushDeviceUseCase$execute$1.label -= Integer.MIN_VALUE;
                obj = deletePushDeviceUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = deletePushDeviceUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String uniqueDeviceID = this.preferencesManager.getUniqueDeviceID();
                    Datamanager datamanager = this.dataManager;
                    deletePushDeviceUseCase$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(unit);
                    deletePushDeviceUseCase$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(uniqueDeviceID);
                    deletePushDeviceUseCase$execute$1.label = 1;
                    obj = datamanager.deleteDeviceToken(uniqueDeviceID, deletePushDeviceUseCase$execute$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (!(((ApiResult) obj) instanceof ApiResult.Success)) {
                    Log.i(FcmFacility.FCM_FACILITY_TAG, "FCM token registered correctly");
                    return null;
                }
                Log.e(FcmFacility.FCM_FACILITY_TAG, "Error due FCM token registration");
                return null;
            }
        }
        deletePushDeviceUseCase$execute$1 = new DeletePushDeviceUseCase$execute$1(this, continuation);
        obj = deletePushDeviceUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = deletePushDeviceUseCase$execute$1.label;
        if (i != 0) {
        }
        if (!(((ApiResult) obj) instanceof ApiResult.Success)) {
        }
    }
}
