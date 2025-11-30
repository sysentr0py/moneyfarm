package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.HeaderRow;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1", f = "InvestmentsViewModel.kt", i = {1}, l = {990, 991}, m = "invokeSuspend", n = {"marketValue"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x003a, code lost:
    
        if (r2 == r1) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c1 A[LOOP:0: B:7:0x006a->B:40:0x01c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Object historicalMarketValueSeries;
        UserDataSource userDataSource2;
        Object historicalNetContributionSeries;
        SeriesEntity seriesEntity;
        MutableStateFlow mutableStateFlow;
        Object value;
        LiveDataResult.Success success;
        LiveDataResult.Success success2;
        SeriesEntity seriesEntity2;
        List list;
        LiveDataResult.Success success3;
        HeaderRow.HistoricalValueState.Error error;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 2;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            historicalMarketValueSeries = userDataSource.getHistoricalMarketValueSeries(this);
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            historicalMarketValueSeries = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seriesEntity = (SeriesEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            historicalNetContributionSeries = obj;
            SeriesEntity seriesEntity3 = (SeriesEntity) ((Either) historicalNetContributionSeries).getOrNull();
            mutableStateFlow = this.this$0.mDashboardCardsFlow;
            final InvestmentsViewModel investmentsViewModel = this.this$0;
            while (true) {
                value = mutableStateFlow.getValue();
                success = (LiveDataResult) value;
                success2 = !(success instanceof LiveDataResult.Success) ? (LiveDataResult.Success) success : null;
                if (success2 != null || (list = (List) success2.getData()) == null) {
                    seriesEntity2 = seriesEntity;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 instanceof HeaderRow) {
                            arrayList.add(obj2);
                        }
                    }
                    HeaderRow headerRow = (HeaderRow) CollectionsKt.firstOrNull((List) arrayList);
                    if (headerRow != null) {
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        int indexOf = mutableList.indexOf(headerRow);
                        if (seriesEntity == null || seriesEntity3 == null) {
                            seriesEntity2 = seriesEntity;
                            error = new HeaderRow.HistoricalValueState.Error(new EmptyStateData.Error(EmptyStateData.Style.Small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13340getDashboardHistoricalValueErrorTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13339getDashboardHistoricalValueErrorDescriptionJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13338getDashboardHistoricalValueErrorCtaJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                                    invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = InvestmentsViewModel$fetchInvestmentsDetailsHistoricalValue$1.invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(InvestmentsViewModel.this);
                                    return invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                                }
                            }));
                        } else {
                            if (seriesEntity.getSeries().size() < i2 || seriesEntity3.getSeries().size() < i2) {
                                error = new HeaderRow.HistoricalValueState.Empty(new EmptyStateData.Generic(EmptyStateData.Style.Small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13346getDashboardHistoricalValueNoDataTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13345getDashboardHistoricalValueNoDataDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("chart-evaluation"), null, 16, null));
                            } else {
                                error = new HeaderRow.HistoricalValueState.Success(new HeaderRow.HistoricalValueState.Success.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13343getDashboardHistoricalValueLegendsMarketValueJxLJQgU(), new MfSParam[0]), seriesEntity, R.color.ChartSecondaryMain, R.color.ChartSecondaryMain), new HeaderRow.HistoricalValueState.Success.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13344getDashboardHistoricalValueLegendsNetContributionJxLJQgU(), new MfSParam[0]), seriesEntity3, R.color.ChartPrimaryMain, R.color.ChartPrimaryMain));
                            }
                            seriesEntity2 = seriesEntity;
                        }
                        mutableList.set(indexOf, HeaderRow.copy$default(headerRow, null, null, null, null, null, null, error, 63, null));
                        success3 = new LiveDataResult.Success(mutableList);
                    } else {
                        seriesEntity2 = seriesEntity;
                        success3 = (LiveDataResult.Success) success;
                    }
                    if (success3 != null) {
                        success = success3;
                    }
                }
                if (!mutableStateFlow.compareAndSet(value, success)) {
                    return Unit.INSTANCE;
                }
                seriesEntity = seriesEntity2;
                i2 = 2;
            }
        }
        SeriesEntity seriesEntity4 = (SeriesEntity) ((Either) historicalMarketValueSeries).getOrNull();
        userDataSource2 = this.this$0.userDataSource;
        this.L$0 = seriesEntity4;
        this.label = 2;
        historicalNetContributionSeries = userDataSource2.getHistoricalNetContributionSeries(this);
        if (historicalNetContributionSeries != coroutine_suspended) {
            seriesEntity = seriesEntity4;
            SeriesEntity seriesEntity32 = (SeriesEntity) ((Either) historicalNetContributionSeries).getOrNull();
            mutableStateFlow = this.this$0.mDashboardCardsFlow;
            final InvestmentsViewModel investmentsViewModel2 = this.this$0;
            while (true) {
                value = mutableStateFlow.getValue();
                success = (LiveDataResult) value;
                if (!(success instanceof LiveDataResult.Success)) {
                }
                if (success2 != null) {
                }
                seriesEntity2 = seriesEntity;
                if (!mutableStateFlow.compareAndSet(value, success)) {
                }
                seriesEntity = seriesEntity2;
                i2 = 2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(InvestmentsViewModel investmentsViewModel) {
        investmentsViewModel.reloadInvestmentsDetailsHistoricalValue();
        return Unit.INSTANCE;
    }
}
