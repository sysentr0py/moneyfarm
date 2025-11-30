package com.moneyfarm.sections.thematics.fragments.themeSelector;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.ThemeType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThemeSelectorViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel$fetchThemes$1", f = "ThemeSelectorViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {68, AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThemeSelectorViewModel$fetchThemes$1$result$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThemeSelectorViewModel$fetchThemes$1$result$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes11.dex */
public final class ThemeSelectorViewModel$fetchThemes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ThemeSelectorViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeSelectorViewModel$fetchThemes$1(ThemeSelectorViewModel themeSelectorViewModel, Continuation<? super ThemeSelectorViewModel$fetchThemes$1> continuation) {
        super(2, continuation);
        this.this$0 = themeSelectorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThemeSelectorViewModel$fetchThemes$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThemeSelectorViewModel$fetchThemes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011d  */
    /* JADX WARN: Type inference failed for: r0v46, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v13, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v7, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        Either left;
        List<String> emptyList;
        Theme theme;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        DefaultRaise defaultRaise2;
        ThematicThresholdUseCase thematicThresholdUseCase;
        Object invoke;
        DefaultRaise defaultRaise3;
        int i;
        int i2;
        int i3;
        int i4;
        ThemeSelectorViewModel themeSelectorViewModel;
        DefaultRaise defaultRaise4;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Datamanager datamanager;
        Object modelPortfolioSatellites$default;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow2 = this.this$0.mThemes;
            mutableStateFlow2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            ThemeSelectorViewModel themeSelectorViewModel2 = this.this$0;
            DefaultRaise defaultRaise5 = new DefaultRaise(false);
            defaultRaise2 = defaultRaise5;
            thematicThresholdUseCase = themeSelectorViewModel2.thematicThresholdUseCase;
            this.L$0 = themeSelectorViewModel2;
            this.L$1 = defaultRaise5;
            this.L$2 = defaultRaise2;
            this.L$3 = defaultRaise2;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.I$3 = 0;
            this.label = 1;
            invoke = thematicThresholdUseCase.invoke(this);
            if (invoke != coroutine_suspended) {
                defaultRaise3 = defaultRaise5;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                themeSelectorViewModel = themeSelectorViewModel2;
                defaultRaise4 = defaultRaise2;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r0 = (Raise) this.L$3;
            obj2 = this.L$2;
            defaultRaise = (DefaultRaise) this.L$0;
            ResultKt.throwOnFailure(obj);
            defaultRaise2 = r0;
            modelPortfolioSatellites$default = obj;
            Pair pair = TuplesKt.to(obj2, defaultRaise2.bind((Either) modelPortfolioSatellites$default));
            defaultRaise.complete();
            left = new Either.Right(pair);
            if (left instanceof Either.Left) {
                mutableStateFlow = this.this$0.mThemes;
                mutableStateFlow.setValue(new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) left).getValue()));
            } else {
                if (!(left instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                Pair pair2 = (Pair) ((Either.Right) left).getValue();
                PortfolioConstraintAmountRange portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) pair2.component1();
                ModelPortfolioComponentsEntity modelPortfolioComponentsEntity = (ModelPortfolioComponentsEntity) pair2.component2();
                this.this$0.thematicThreshold = portfolioConstraintAmountRange;
                ArrayList<Theme> availableThemes = this.this$0.getAvailableThemes();
                Feature.ThematicSortedThemes.SortedThemesContract sortedThemesContract = (Feature.ThematicSortedThemes.SortedThemesContract) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.ThematicSortedThemes(), Reflection.getOrCreateKotlinClass(Feature.ThematicSortedThemes.SortedThemesContract.class));
                if (sortedThemesContract == null || (emptyList = sortedThemesContract.getThemes()) == null) {
                    emptyList = CollectionsKt.emptyList();
                }
                List<ModelPortfolioComponentsEntity.Component> components = modelPortfolioComponentsEntity.getComponents();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(components, 10));
                Iterator it = components.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ModelPortfolioComponentsEntity.Component) it.next()).getId());
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.size() != emptyList.size() || !Intrinsics.areEqual(CollectionsKt.toSet(emptyList), CollectionsKt.toSet(arrayList2))) {
                    emptyList = CollectionsKt.emptyList();
                }
                availableThemes.clear();
                List<ModelPortfolioComponentsEntity.Component> components2 = modelPortfolioComponentsEntity.getComponents();
                ArrayList arrayList3 = new ArrayList();
                for (ModelPortfolioComponentsEntity.Component component : components2) {
                    ThemeType fromId = ThemeType.INSTANCE.fromId(component.getId());
                    if (fromId != null) {
                        theme = new Theme(component.getId(), fromId, component.getInvestmentStyle() == InvestmentStyleEntity.ESG);
                    } else {
                        theme = null;
                    }
                    if (theme != null) {
                        arrayList3.add(theme);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                Iterable<IndexedValue> withIndex = CollectionsKt.withIndex(emptyList);
                final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(withIndex, 10)), 16));
                for (IndexedValue indexedValue : withIndex) {
                    Pair pair3 = TuplesKt.to(indexedValue.component2(), Boxing.boxInt(indexedValue.getIndex()));
                    linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                }
                final Comparator nullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
                availableThemes.addAll(CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel$fetchThemes$1$invokeSuspend$lambda$6$$inlined$sortByList$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return nullsLast.compare((Integer) linkedHashMap.get(((Theme) t).getId()), (Integer) linkedHashMap.get(((Theme) t2).getId()));
                    }
                }));
                this.this$0.generateThemesForUI();
            }
            return Unit.INSTANCE;
        }
        int i6 = this.I$3;
        int i7 = this.I$2;
        int i8 = this.I$1;
        int i9 = this.I$0;
        ?? r10 = (Raise) this.L$3;
        ?? r11 = (Raise) this.L$2;
        defaultRaise3 = (DefaultRaise) this.L$1;
        ThemeSelectorViewModel themeSelectorViewModel3 = (ThemeSelectorViewModel) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            themeSelectorViewModel = themeSelectorViewModel3;
            defaultRaise4 = r10;
            defaultRaise2 = r11;
            i4 = i9;
            i3 = i8;
            i2 = i7;
            i = i6;
            invoke = obj;
        } catch (RaiseCancellationException e2) {
            e = e2;
            defaultRaise = defaultRaise3;
            defaultRaise.complete();
            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
            if (left instanceof Either.Left) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            defaultRaise = defaultRaise3;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        Object bind = defaultRaise4.bind((Either<? extends Error, ? extends Object>) invoke);
        portfolioRecommendationRepository = themeSelectorViewModel.recommendationRepository;
        datamanager = themeSelectorViewModel.dataManager;
        PlatformEntity platformEntity = datamanager.getPlatformEntity();
        this.L$0 = defaultRaise3;
        this.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
        this.L$2 = bind;
        this.L$3 = defaultRaise2;
        this.I$0 = i4;
        this.I$1 = i3;
        this.I$2 = i2;
        this.I$3 = i;
        this.label = 2;
        modelPortfolioSatellites$default = PortfolioRecommendationRepository.getModelPortfolioSatellites$default(portfolioRecommendationRepository, null, platformEntity, this, 1, null);
        if (modelPortfolioSatellites$default != coroutine_suspended) {
            defaultRaise = defaultRaise3;
            obj2 = bind;
            Pair pair4 = TuplesKt.to(obj2, defaultRaise2.bind((Either) modelPortfolioSatellites$default));
            defaultRaise.complete();
            left = new Either.Right(pair4);
            if (left instanceof Either.Left) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
