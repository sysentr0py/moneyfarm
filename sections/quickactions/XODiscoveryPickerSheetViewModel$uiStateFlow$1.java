package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: XODiscoveryPickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;", "privateModeEnabled", "", "listItems", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$uiStateFlow$1", f = "XODiscoveryPickerSheetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class XODiscoveryPickerSheetViewModel$uiStateFlow$1 extends SuspendLambda implements Function3<Boolean, LiveDataResult<List<? extends XODiscoveryPickerUIModel.Item>>, Continuation<? super XODiscoveryPickerUIModel>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public XODiscoveryPickerSheetViewModel$uiStateFlow$1(Continuation<? super XODiscoveryPickerSheetViewModel$uiStateFlow$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, LiveDataResult<List<? extends XODiscoveryPickerUIModel.Item>> liveDataResult, Continuation<? super XODiscoveryPickerUIModel> continuation) {
        return invoke(bool.booleanValue(), (LiveDataResult<List<XODiscoveryPickerUIModel.Item>>) liveDataResult, continuation);
    }

    public final Object invoke(boolean z, LiveDataResult<List<XODiscoveryPickerUIModel.Item>> liveDataResult, Continuation<? super XODiscoveryPickerUIModel> continuation) {
        XODiscoveryPickerSheetViewModel$uiStateFlow$1 xODiscoveryPickerSheetViewModel$uiStateFlow$1 = new XODiscoveryPickerSheetViewModel$uiStateFlow$1(continuation);
        xODiscoveryPickerSheetViewModel$uiStateFlow$1.Z$0 = z;
        xODiscoveryPickerSheetViewModel$uiStateFlow$1.L$0 = liveDataResult;
        return xODiscoveryPickerSheetViewModel$uiStateFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        LiveDataResult liveDataResult = (LiveDataResult) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new XODiscoveryPickerUIModel(z, liveDataResult);
    }
}
