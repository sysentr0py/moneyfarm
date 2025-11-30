package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.moneyfarm.sections.recommendationReview.models.ThemeModel;
import com.moneyfarm.sections.thematics.flow.mappers.UIThemeMapper;
import com.moneyfarm.sections.thematics.models.ClickedTheme;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.ThemeType;
import com.moneyfarm.sections.thematics.models.UITheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2", f = "RecommendationReviewViewModel.kt", i = {0}, l = {488}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    final /* synthetic */ UIThemeMapper $uiThemeMapper;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2(RecommendationReviewViewModel recommendationReviewViewModel, UIThemeMapper uIThemeMapper, Continuation<? super RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
        this.$uiThemeMapper = uIThemeMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2 recommendationReviewViewModel$updatePortfolioCustomizationThemes$2 = new RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2(this.this$0, this.$uiThemeMapper, continuation);
        recommendationReviewViewModel$updatePortfolioCustomizationThemes$2.L$0 = obj;
        return recommendationReviewViewModel$updatePortfolioCustomizationThemes$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object obj2;
        List list;
        ArrayList arrayList2;
        MutableStateFlow mutableStateFlow;
        boolean isThematicComponentVisible;
        List list2;
        List themesAlerts;
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = this.this$0.availableThemes;
            arrayList.clear();
            List<ModelPortfolioComponentsEntity.Component> availableSatellites = recommendationReviewState.getAvailableSatellites();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = availableSatellites.iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    break;
                }
                ModelPortfolioComponentsEntity.Component component = (ModelPortfolioComponentsEntity.Component) it.next();
                ThemeType fromId = ThemeType.INSTANCE.fromId(component.getId());
                if (fromId != null) {
                    obj2 = new Theme(component.getId(), fromId, component.getInvestmentStyle() == InvestmentStyleEntity.ESG);
                }
                if (obj2 != null) {
                    arrayList3.add(obj2);
                }
            }
            arrayList.addAll(arrayList3);
            list = this.this$0.themeCarouselItems;
            RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
            UIThemeMapper uIThemeMapper = this.$uiThemeMapper;
            list.clear();
            arrayList2 = recommendationReviewViewModel.availableThemes;
            ArrayList arrayList4 = arrayList2;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(invokeSuspend$getTheme(recommendationReviewState, recommendationReviewViewModel, uIThemeMapper.mapFrom((Theme) it2.next())));
            }
            list.addAll(arrayList5);
            mutableStateFlow = this.this$0.uiStateThemesFlow;
            isThematicComponentVisible = this.this$0.isThematicComponentVisible(recommendationReviewState);
            if (isThematicComponentVisible) {
                list2 = this.this$0.themeCarouselItems;
                themesAlerts = this.this$0.themesAlerts();
                obj2 = new RecommendationReviewUiState.Themes(list2, themesAlerts);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            this.label = 1;
            if (mutableStateFlow.emit(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    private static final ThemeModel invokeSuspend$getTheme(final RecommendationReviewState recommendationReviewState, final RecommendationReviewViewModel recommendationReviewViewModel, final UITheme uITheme) {
        ButtonSimpleModel themeCta;
        String id = uITheme.getId();
        String title = uITheme.getTitle();
        int illustration = uITheme.getIllustration();
        List createListBuilder = CollectionsKt.createListBuilder();
        if (uITheme.getIsESG()) {
            createListBuilder.add(new Tag(MfTag.Style.Esg, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), null, 4, null));
        }
        Unit unit = Unit.INSTANCE;
        List build = CollectionsKt.build(createListBuilder);
        boolean isSelectedPortfolioSuitableForThematics = recommendationReviewState.isSelectedPortfolioSuitableForThematics();
        themeCta = recommendationReviewViewModel.getThemeCta(uITheme.getId(), recommendationReviewState.getSelectedThemes().contains(uITheme.getId()), new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$getTheme$lambda$1;
                invokeSuspend$getTheme$lambda$1 = RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2.invokeSuspend$getTheme$lambda$1(RecommendationReviewViewModel.this);
                return invokeSuspend$getTheme$lambda$1;
            }
        });
        return new ThemeModel(id, title, illustration, build, isSelectedPortfolioSuitableForThematics, themeCta, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$getTheme$lambda$2;
                invokeSuspend$getTheme$lambda$2 = RecommendationReviewViewModel$updatePortfolioCustomizationThemes$2.invokeSuspend$getTheme$lambda$2(RecommendationReviewViewModel.this, uITheme, recommendationReviewState);
                return invokeSuspend$getTheme$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$getTheme$lambda$1(RecommendationReviewViewModel recommendationReviewViewModel) {
        recommendationReviewViewModel.selectSatellites();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$getTheme$lambda$2(RecommendationReviewViewModel recommendationReviewViewModel, UITheme uITheme, RecommendationReviewState recommendationReviewState) {
        MutableLiveData mutableLiveData;
        ArrayList arrayList;
        mutableLiveData = recommendationReviewViewModel.mClickedThemeLiveData;
        String id = uITheme.getId();
        arrayList = recommendationReviewViewModel.availableThemes;
        mutableLiveData.setValue(new ClickedTheme(id, arrayList, recommendationReviewState.getSelectedThemes()));
        return Unit.INSTANCE;
    }
}
