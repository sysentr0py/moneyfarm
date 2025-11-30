package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.BorderedListKt;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.composables.utils.BorderedListActionHandler;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemBorderedListFragment.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemBorderedListFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease", "data", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemBorderedListFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemBorderedList;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Bordered List");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-398067861, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10(DevOptsDesignSystemBorderedListFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return unit;
            }
        }));
        Unit unit = Unit.INSTANCE;
        addContent(parent, composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10(final DevOptsDesignSystemBorderedListFragment devOptsDesignSystemBorderedListFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C31@1424L1229,31@1409L1244:DevOptsDesignSystemBorderedListFragment.kt#gtztbd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-398067861, i, -1, "com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment.setup.<anonymous>.<anonymous>.<anonymous> (DevOptsDesignSystemBorderedListFragment.kt:31)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1836529519, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10$lambda$9(DevOptsDesignSystemBorderedListFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10$lambda$9(final DevOptsDesignSystemBorderedListFragment devOptsDesignSystemBorderedListFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C32@1462L1165,32@1454L1173:DevOptsDesignSystemBorderedListFragment.kt#gtztbd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1836529519, i, -1, "com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment.setup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DevOptsDesignSystemBorderedListFragment.kt:32)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1331583573, true, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(DevOptsDesignSystemBorderedListFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(final DevOptsDesignSystemBorderedListFragment devOptsDesignSystemBorderedListFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1508L42,34@1597L700,51@2499L98,48@2331L266:DevOptsDesignSystemBorderedListFragment.kt#gtztbd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1331583573, i, -1, "com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment.setup.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DevOptsDesignSystemBorderedListFragment.kt:33)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 248442069, "CC(remember):DevOptsDesignSystemBorderedListFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(BorderedListKt.previewData(), null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 248445575, "CC(remember):DevOptsDesignSystemBorderedListFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new BorderedListActionHandler(setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1(mutableState), new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unit;
                        unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$3(MutableState.this, (List) obj);
                        return unit;
                    }
                }, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit;
                        unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(DevOptsDesignSystemBorderedListFragment.this, (BorderedListData.Item) obj, (BorderedListData.Action.Info) obj2);
                        return unit;
                    }
                }), null, 2, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            List<BorderedListData> list = setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 248473837, "CC(remember):DevOptsDesignSystemBorderedListFragment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemBorderedListFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unit;
                        unit = DevOptsDesignSystemBorderedListFragment.setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(MutableState.this, (BorderedListData.Item) obj);
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BorderedListKt.BorderedList(list, fillMaxWidth$default, false, (Function1) rememberedValue3, composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final List<BorderedListData> setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1(MutableState<List<BorderedListData>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$3(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$5$lambda$4(DevOptsDesignSystemBorderedListFragment devOptsDesignSystemBorderedListFragment, BorderedListData.Item item, BorderedListData.Action.Info action) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        isNotAttached.showInfoSheet(devOptsDesignSystemBorderedListFragment, item.getLabel(), action.getMarkdown());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(MutableState mutableState, BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BorderedListActionHandler) mutableState.getValue()).onAction(it);
        return Unit.INSTANCE;
    }
}
