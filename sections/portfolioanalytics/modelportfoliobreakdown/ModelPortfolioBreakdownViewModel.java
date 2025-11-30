package com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdown;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ModelPortfolioBreakdownViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdownViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$State;", "", "Lcom/moneyfarm/sections/portfolioanalytics/modelportfoliobreakdown/ModelPortfolioBreakdown$UserIntent;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "breakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "modelPortfolioId", "", "sortedBreakdown", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ModelPortfolioBreakdownViewModel extends MviViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ModelPortfolioBreakdown.State> _state;
    private final ModelPortfolioBreakdownEntity breakdown;
    private final String modelPortfolioId;
    private final ModelPortfolioBreakdownEntity sortedBreakdown;
    private final StateFlow<ModelPortfolioBreakdown.State> state;

    public ModelPortfolioBreakdownViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Object obj = savedStateHandle.get(ModelPortfolioBreakdownActivity.PARAM_BREAKDOWN);
        if (obj != null) {
            ModelPortfolioBreakdownEntity modelPortfolioBreakdownEntity = (ModelPortfolioBreakdownEntity) obj;
            this.breakdown = modelPortfolioBreakdownEntity;
            Object obj2 = savedStateHandle.get(ModelPortfolioBreakdownActivity.PARAM_MODEL_PORTFOLIO_ID);
            if (obj2 != null) {
                this.modelPortfolioId = (String) obj2;
                List<ModelPortfolioBreakdownEntity.Instrument> instruments = modelPortfolioBreakdownEntity.getInstruments();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : instruments) {
                    String assetClassId = ((ModelPortfolioBreakdownEntity.Instrument) obj3).getAssetClassId();
                    Object obj4 = linkedHashMap.get(assetClassId);
                    if (obj4 == null) {
                        obj4 = (List) new ArrayList();
                        linkedHashMap.put(assetClassId, obj4);
                    }
                    ((List) obj4).add(obj3);
                }
                List list = MapsKt.toList(linkedHashMap);
                final Function2 function2 = new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        int sortedBreakdown$lambda$3;
                        sortedBreakdown$lambda$3 = ModelPortfolioBreakdownViewModel.sortedBreakdown$lambda$3((Pair) obj5, (Pair) obj6);
                        return Integer.valueOf(sortedBreakdown$lambda$3);
                    }
                };
                List sortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownViewModel$$ExternalSyntheticLambda1
                    @Override // java.util.Comparator
                    public final int compare(Object obj5, Object obj6) {
                        int sortedBreakdown$lambda$4;
                        sortedBreakdown$lambda$4 = ModelPortfolioBreakdownViewModel.sortedBreakdown$lambda$4(Function2.this, obj5, obj6);
                        return sortedBreakdown$lambda$4;
                    }
                });
                ArrayList arrayList = new ArrayList();
                Iterator it = sortedWith.iterator();
                while (it.hasNext()) {
                    CollectionsKt.addAll(arrayList, CollectionsKt.sortedWith((List) ((Pair) it.next()).component2(), new Comparator() { // from class: com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownViewModel$sortedBreakdown$lambda$6$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Double.valueOf(((ModelPortfolioBreakdownEntity.Instrument) t2).getWeight()), Double.valueOf(((ModelPortfolioBreakdownEntity.Instrument) t).getWeight()));
                        }
                    }));
                }
                ModelPortfolioBreakdownEntity copy$default = ModelPortfolioBreakdownEntity.copy$default(modelPortfolioBreakdownEntity, null, null, arrayList, 3, null);
                this.sortedBreakdown = copy$default;
                MutableStateFlow<ModelPortfolioBreakdown.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new ModelPortfolioBreakdown.State(copy$default, this.modelPortfolioId));
                this._state = MutableStateFlow;
                this.state = MutableStateFlow;
                return;
            }
            throw new IllegalArgumentException("ModelPortfolioId is required but was not provided in savedStateHandle".toString());
        }
        throw new IllegalArgumentException("ModelPortfolioBreakdown is required but was not provided in savedStateHandle".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortedBreakdown$lambda$4(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortedBreakdown$lambda$3(Pair pair, Pair pair2) {
        String str = (String) pair.component1();
        String str2 = (String) pair2.component1();
        PortfolioCommons.Asset asset = PortfolioCommons.Asset.INSTANCE.asset(str);
        PortfolioCommons.Asset asset2 = PortfolioCommons.Asset.INSTANCE.asset(str2);
        if (asset == asset2) {
            return 0;
        }
        return asset.ordinal() < asset2.ordinal() ? -1 : 1;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<ModelPortfolioBreakdown.State> getState() {
        return this.state;
    }
}
