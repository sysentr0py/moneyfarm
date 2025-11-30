package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.legacy.Asset;
import com.moneyfarm.data.legacy.AssetAllocation;
import com.moneyfarm.data.utils.ApiResult;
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
/* compiled from: VMPortfolioOverview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioOverview$fetchAssetAllocation$1", f = "VMPortfolioOverview.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMPortfolioOverview$fetchAssetAllocation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VMPortfolioOverview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioOverview$fetchAssetAllocation$1(VMPortfolioOverview vMPortfolioOverview, Continuation<? super VMPortfolioOverview$fetchAssetAllocation$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioOverview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioOverview$fetchAssetAllocation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioOverview$fetchAssetAllocation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<Asset[]> mutableLiveData;
        MutableLiveData<Asset[]> mutableLiveData2;
        AssetAllocation assetAllocation;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Asset[] assetArr = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<Asset[]> mAssetAllocationLiveData = this.this$0.getMAssetAllocationLiveData();
            try {
                this.L$0 = mAssetAllocationLiveData;
                this.L$1 = mAssetAllocationLiveData;
                this.label = 1;
                Object assetAllocation2 = this.this$0.getDatamanager().getAssetAllocation(this.this$0.getAssetAllocationUrl(), this);
                if (assetAllocation2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData2 = mAssetAllocationLiveData;
                obj = assetAllocation2;
                mutableLiveData = mutableLiveData2;
            } catch (Exception unused) {
                mutableLiveData = mAssetAllocationLiveData;
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.setValue(assetArr);
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData2 = (MutableLiveData) this.L$1;
            mutableLiveData = (MutableLiveData) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.setValue(assetArr);
                return Unit.INSTANCE;
            }
        }
        ApiResult.Success success = obj instanceof ApiResult.Success ? (ApiResult.Success) obj : null;
        if (success != null && (assetAllocation = (AssetAllocation) success.getValue()) != null) {
            assetArr = assetAllocation.getAssets();
        }
        mutableLiveData2.setValue(assetArr);
        return Unit.INSTANCE;
    }
}
