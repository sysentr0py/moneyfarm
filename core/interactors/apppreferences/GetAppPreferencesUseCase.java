package com.moneyfarm.core.interactors.apppreferences;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.AppPreferences;
import com.moneyfarm.data.utils.ApiResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetAppPreferencesUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "", "", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "execute", "input", "(Ljava/lang/Void;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetAppPreferencesUseCase extends AbsUseCase {
    public static final int $stable = 8;
    private final Datamanager dataManager;
    private final PreferencesManager preferencesManager;

    public GetAppPreferencesUseCase(Datamanager dataManager, PreferencesManager preferencesManager) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        this.dataManager = dataManager;
        this.preferencesManager = preferencesManager;
    }

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public /* bridge */ /* synthetic */ Object execute(Object obj, Continuation continuation) {
        return execute((Void) obj, (Continuation<? super Boolean>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Void r5, Continuation<? super Boolean> continuation) {
        GetAppPreferencesUseCase$execute$1 getAppPreferencesUseCase$execute$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof GetAppPreferencesUseCase$execute$1) {
            getAppPreferencesUseCase$execute$1 = (GetAppPreferencesUseCase$execute$1) continuation;
            if ((getAppPreferencesUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                getAppPreferencesUseCase$execute$1.label -= Integer.MIN_VALUE;
                Object obj = getAppPreferencesUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getAppPreferencesUseCase$execute$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Datamanager datamanager = this.dataManager;
                    getAppPreferencesUseCase$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(r5);
                    getAppPreferencesUseCase$execute$1.label = 1;
                    obj = datamanager.getAppPreferences(getAppPreferencesUseCase$execute$1);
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
                    PerformanceType performanceType = ((AppPreferences) ((ApiResult.Success) apiResult).getValue()).getPerformanceType();
                    if (performanceType != null) {
                        this.preferencesManager.setPortfolioPerformanceType(performanceType);
                    }
                } else {
                    if (!(apiResult instanceof ApiResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }
        }
        getAppPreferencesUseCase$execute$1 = new GetAppPreferencesUseCase$execute$1(this, continuation);
        Object obj2 = getAppPreferencesUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getAppPreferencesUseCase$execute$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
        return Boxing.boxBoolean(z2);
    }
}
