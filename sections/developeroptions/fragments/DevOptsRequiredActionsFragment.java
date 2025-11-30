package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.ds.composables.MessageKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsRequiredActionsFragment.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0017J\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsRequiredActionsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsRequiredActionsFragment extends MfAbsFragment {
    public static final int $stable = 8;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        final List<RequiredActionsUseCase.Action> testActions = RequiredActionsUseCase.INSTANCE.testActions();
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.RequiredActions;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1924694357, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreateView$lambda$6$lambda$5;
                onCreateView$lambda$6$lambda$5 = DevOptsRequiredActionsFragment.onCreateView$lambda$6$lambda$5(testActions, (Composer) obj, ((Integer) obj2).intValue());
                return onCreateView$lambda$6$lambda$5;
            }
        }));
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5(final List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1794L780,41@1779L795:DevOptsRequiredActionsFragment.kt#8ke9p8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1924694357, i, -1, "com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment.onCreateView.<anonymous>.<anonymous> (DevOptsRequiredActionsFragment.kt:41)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(648059089, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$6$lambda$5$lambda$4;
                    onCreateView$lambda$6$lambda$5$lambda$4 = DevOptsRequiredActionsFragment.onCreateView$lambda$6$lambda$5$lambda$4(list, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5$lambda$4(final List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1836L716,42@1820L732:DevOptsRequiredActionsFragment.kt#8ke9p8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(648059089, i, -1, "com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (DevOptsRequiredActionsFragment.kt:42)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1079146575, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreateView$lambda$6$lambda$5$lambda$4$lambda$3;
                    onCreateView$lambda$6$lambda$5$lambda$4$lambda$3 = DevOptsRequiredActionsFragment.onCreateView$lambda$6$lambda$5$lambda$4$lambda$3(list, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreateView$lambda$6$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5$lambda$4$lambda$3(final List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2188L338,43@1866L660:DevOptsRequiredActionsFragment.kt#8ke9p8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1079146575, i, -1, "com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DevOptsRequiredActionsFragment.kt:43)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1972728637, "CC(remember):DevOptsRequiredActionsFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(list);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = DevOptsRequiredActionsFragment.onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(list, (LazyListScope) obj);
                        return onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(fillMaxSize$default, null, m1214PaddingValues0680j_4, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 6, 490);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(final List list, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final DevOptsRequiredActionsFragment$onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1 devOptsRequiredActionsFragment$onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RequiredActionsUseCase.Action action) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RequiredActionsUseCase.Action) obj);
            }
        };
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsRequiredActionsFragment$onCreateView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                RequiredActionsUseCase.Action action = (RequiredActionsUseCase.Action) list.get(i);
                composer.startReplaceGroup(-887508894);
                ComposerKt.sourceInformation(composer, "CN(item)*50@2283L179:DevOptsRequiredActionsFragment.kt#8ke9p8");
                MessageKt.Message(action.getData(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, MessageData.$stable | 48, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
