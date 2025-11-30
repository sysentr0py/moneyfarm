package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PipFees.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/fees/PipFees;", "", "<init>", "()V", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getBottomSheetData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getManagementFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PipFees {
    public static final int $stable = 0;
    public static final PipFees INSTANCE = new PipFees();
    private static final ProductEntity product = ProductEntity.PipDiscretionary;
    private static final PlatformEntity platform = PlatformEntity.IT;

    private PipFees() {
    }

    public final StateFlow<FeesUtils.FeesUI> getBottomSheetData(Datamanager datamanager, GetCustomManagementFeesUseCase getManagementFeesUseCase, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(getManagementFeesUseCase, "getManagementFeesUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new FeesUtils.FeesUI.Loading(false));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PipFees$getBottomSheetData$1$1(MutableStateFlow, getManagementFeesUseCase, datamanager, null), 3, null);
        return MutableStateFlow;
    }
}
