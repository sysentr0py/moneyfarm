package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdvancedFiltersViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel$loadFilters$1", f = "AdvancedFiltersViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedFiltersViewModel$loadFilters$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssetTypeEntity $assetType;
    int label;
    final /* synthetic */ AdvancedFiltersViewModel this$0;

    /* compiled from: AdvancedFiltersViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedFiltersViewModel$loadFilters$1(AdvancedFiltersViewModel advancedFiltersViewModel, AssetTypeEntity assetTypeEntity, Continuation<? super AdvancedFiltersViewModel$loadFilters$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedFiltersViewModel;
        this.$assetType = assetTypeEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedFiltersViewModel$loadFilters$1(this.this$0, this.$assetType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdvancedFiltersViewModel$loadFilters$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        r1 = r8.this$0._state;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        r9 = r1.getValue();
        r2 = (com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState) r9;
        r3 = r9.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00be, code lost:
    
        if (r3 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c0, code lost:
    
        r3 = "Failed to load filters";
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        SavedStateHandle savedStateHandle;
        SavedStateHandle savedStateHandle2;
        List<AdvancedFilterGroup> aLL_FILTERS$app_playStoreRelease;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, AdvancedFilterViewState.Loading.INSTANCE));
            savedStateHandle = this.this$0.savedStateHandle;
            Map map = (Map) savedStateHandle.get("working_values");
            savedStateHandle2 = this.this$0.savedStateHandle;
            Map map2 = (Map) savedStateHandle2.get("applied_values");
            AssetTypeEntity assetTypeEntity = this.$assetType;
            switch (assetTypeEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()]) {
                case -1:
                    aLL_FILTERS$app_playStoreRelease = AdvancedFiltersViewModel.INSTANCE.getALL_FILTERS$app_playStoreRelease();
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    aLL_FILTERS$app_playStoreRelease = AdvancedFiltersViewModel.INSTANCE.getETF_FILTERS$app_playStoreRelease();
                    break;
                case 2:
                case 3:
                    aLL_FILTERS$app_playStoreRelease = AdvancedFiltersViewModel.INSTANCE.getBOND_FILTERS$app_playStoreRelease();
                    break;
                case 4:
                    aLL_FILTERS$app_playStoreRelease = AdvancedFiltersViewModel.INSTANCE.getSTOCK_FILTERS$app_playStoreRelease();
                    break;
                case 5:
                case 6:
                case 7:
                    aLL_FILTERS$app_playStoreRelease = AdvancedFiltersViewModel.INSTANCE.getALL_FILTERS$app_playStoreRelease();
                    break;
            }
            mutableStateFlow2 = this.this$0._state;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, new AdvancedFilterViewState.FiltersReady(new AdvancedFiltersState(aLL_FILTERS$app_playStoreRelease, map == null ? MapsKt.emptyMap() : map, map2 == null ? MapsKt.emptyMap() : map2), null, 2, null)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
