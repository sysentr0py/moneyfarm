package com.moneyfarm.sections.thematics.fragments.themeSelector;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.thematics.flow.mappers.UIThemeMapper;
import com.moneyfarm.sections.thematics.models.ClickedTheme;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.UITheme;
import com.moneyfarm.sections.thematics.models.UIThemeDetailed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ThemeSelectorViewModel.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160)J\u0006\u00102\u001a\u000200J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001d0)J\b\u00103\u001a\u000200H\u0002J\u0006\u00104\u001a\u000200R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R,\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0015j\b\u0012\u0004\u0012\u00020\u001d`\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\"\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010!\u001a\u0004\u0018\u00010\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(0'X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(0,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorViewModel;", "Lcom/moneyfarm/MfViewModel;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "recommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "thematicThresholdUseCase", "Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;)V", "mUIThemeMapper", "Lcom/moneyfarm/sections/thematics/flow/mappers/UIThemeMapper;", "mClickedThemeLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/thematics/models/ClickedTheme;", "clickedThemeLiveData", "getClickedThemeLiveData", "()Landroidx/lifecycle/MutableLiveData;", "selectedThemes", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getSelectedThemes", "()Ljava/util/ArrayList;", "isAnyThemeSelected", "", "availableThemes", "Lcom/moneyfarm/sections/thematics/models/Theme;", "getAvailableThemes$annotations", "()V", "getAvailableThemes", "value", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "thematicThreshold", "getThematicThreshold", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "mThemes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/thematics/models/UIThemeDetailed;", "themesFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getThemesFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "selectThemes", "", "ids", "fetchThemes", "generateThemesForUI", "trackThemesSelectionEvent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeSelectorViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final ArrayList<Theme> availableThemes;
    private final Datamanager dataManager;
    private final MutableLiveData<ClickedTheme> mClickedThemeLiveData;
    private final MutableStateFlow<LiveDataResult<List<UIThemeDetailed>>> mThemes;
    private final UIThemeMapper mUIThemeMapper;
    private final PortfolioRecommendationRepository recommendationRepository;
    private final ArrayList<String> selectedThemes;
    private PortfolioConstraintAmountRange thematicThreshold;
    private final ThematicThresholdUseCase thematicThresholdUseCase;
    private final Trackers trackers;

    public static /* synthetic */ void getAvailableThemes$annotations() {
    }

    public ThemeSelectorViewModel(Datamanager dataManager, PortfolioRecommendationRepository recommendationRepository, Trackers trackers, ThematicThresholdUseCase thematicThresholdUseCase) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(recommendationRepository, "recommendationRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(thematicThresholdUseCase, "thematicThresholdUseCase");
        this.dataManager = dataManager;
        this.recommendationRepository = recommendationRepository;
        this.trackers = trackers;
        this.thematicThresholdUseCase = thematicThresholdUseCase;
        this.mUIThemeMapper = new UIThemeMapper();
        this.mClickedThemeLiveData = new MutableLiveData<>(null);
        this.selectedThemes = new ArrayList<>();
        this.availableThemes = new ArrayList<>();
        this.mThemes = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
    }

    public final MutableLiveData<ClickedTheme> getClickedThemeLiveData() {
        return this.mClickedThemeLiveData;
    }

    public final ArrayList<String> getSelectedThemes() {
        return this.selectedThemes;
    }

    public final boolean isAnyThemeSelected() {
        return this.selectedThemes.size() > 0;
    }

    public final ArrayList<Theme> getAvailableThemes() {
        return this.availableThemes;
    }

    public final PortfolioConstraintAmountRange getThematicThreshold() {
        return this.thematicThreshold;
    }

    public final StateFlow<LiveDataResult<List<UIThemeDetailed>>> getThemesFlow() {
        return this.mThemes;
    }

    public final void selectThemes(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList<String> arrayList = this.selectedThemes;
        arrayList.clear();
        arrayList.addAll(ids);
        generateThemesForUI();
    }

    public final void fetchThemes() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThemeSelectorViewModel$fetchThemes$1(this, null), 3, null);
    }

    /* renamed from: getSelectedThemes, reason: collision with other method in class */
    public final List<Theme> m20948getSelectedThemes() {
        ArrayList<Theme> arrayList = this.availableThemes;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (this.selectedThemes.contains(((Theme) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private static final void generateThemesForUI$handleThemeSelection(ThemeSelectorViewModel themeSelectorViewModel, String str) {
        if (themeSelectorViewModel.selectedThemes.contains(str)) {
            themeSelectorViewModel.selectedThemes.remove(str);
        } else {
            themeSelectorViewModel.selectedThemes.add(str);
        }
        themeSelectorViewModel.generateThemesForUI();
    }

    private static final UIThemeDetailed generateThemesForUI$createTheme(final ThemeSelectorViewModel themeSelectorViewModel, Theme theme) {
        final UITheme mapFrom = themeSelectorViewModel.mUIThemeMapper.mapFrom(theme);
        return new UIThemeDetailed(mapFrom.getId(), mapFrom.getTitle(), mapFrom.getIllustration(), mapFrom.getIsESG(), new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemeSelectorViewModel.generateThemesForUI$createTheme$lambda$4$lambda$2(UITheme.this, themeSelectorViewModel, view);
            }
        }, new View.OnClickListener() { // from class: com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemeSelectorViewModel.generateThemesForUI$createTheme$lambda$4$lambda$3(ThemeSelectorViewModel.this, mapFrom, view);
            }
        }, themeSelectorViewModel.selectedThemes.contains(mapFrom.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateThemesForUI$createTheme$lambda$4$lambda$2(UITheme uITheme, ThemeSelectorViewModel themeSelectorViewModel, View view) {
        generateThemesForUI$handleThemeSelection(themeSelectorViewModel, uITheme.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateThemesForUI$createTheme$lambda$4$lambda$3(ThemeSelectorViewModel themeSelectorViewModel, UITheme uITheme, View view) {
        themeSelectorViewModel.trackers.trackEvent(new TrackableEvent.OpenThemeDetails());
        themeSelectorViewModel.mClickedThemeLiveData.setValue(new ClickedTheme(uITheme.getId(), themeSelectorViewModel.availableThemes, themeSelectorViewModel.selectedThemes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateThemesForUI() {
        MutableStateFlow<LiveDataResult<List<UIThemeDetailed>>> mutableStateFlow = this.mThemes;
        ArrayList<Theme> arrayList = this.availableThemes;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(generateThemesForUI$createTheme(this, (Theme) it.next()));
        }
        mutableStateFlow.setValue(new LiveDataResult.Success(arrayList2));
    }

    public final void trackThemesSelectionEvent() {
        Trackers trackers = this.trackers;
        List<Theme> m20948getSelectedThemes = m20948getSelectedThemes();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(m20948getSelectedThemes, 10));
        Iterator<T> it = m20948getSelectedThemes.iterator();
        while (it.hasNext()) {
            arrayList.add(((Theme) it.next()).getId());
        }
        trackers.trackEvent(new TrackableEvent.ThemeSelectionConfirmation(arrayList));
    }
}
