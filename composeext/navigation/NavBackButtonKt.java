package com.moneyfarm.composeext.navigation;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: NavBackButton.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a,\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a,\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\u001a*\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0003¢\u0006\u0002\u0010\t\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"NavBackButtonDefaultIcon", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NavBackButton", "icon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "NavCloseButtonDefaultIcon", "NavCloseButton", "NavButton", "NavBackButtonPreview", "(Landroidx/compose/runtime/Composer;I)V", "NavCloseButtonPreview", "compose-ext_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class NavBackButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavBackButton$lambda$1(Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        NavBackButton(modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavBackButtonDefaultIcon$lambda$0(Modifier modifier, int i, int i2, Composer composer, int i3) {
        NavBackButtonDefaultIcon(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavBackButtonPreview$lambda$8(int i, Composer composer, int i2) {
        NavBackButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavButton$lambda$7(Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        NavButton(modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavCloseButton$lambda$3(Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        NavCloseButton(modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavCloseButtonDefaultIcon$lambda$2(Modifier modifier, int i, int i2, Composer composer, int i3) {
        NavCloseButtonDefaultIcon(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavCloseButtonPreview$lambda$9(int i, Composer composer, int i2) {
        NavCloseButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void NavBackButtonDefaultIcon(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(50175285);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavBackButtonDefaultIcon)N(modifier)16@662L91:NavBackButton.kt#sk27ji");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(50175285, i3, -1, "com.moneyfarm.composeext.navigation.NavBackButtonDefaultIcon (NavBackButton.kt:16)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-left-01"), null, modifier2, 0L, false, 0, startRestartGroup, HugeIcons.$stable | 48 | ((i3 << 6) & 896), 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavBackButtonDefaultIcon$lambda$0;
                    NavBackButtonDefaultIcon$lambda$0 = NavBackButtonKt.NavBackButtonDefaultIcon$lambda$0(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return NavBackButtonDefaultIcon$lambda$0;
                }
            });
        }
    }

    public static final void NavBackButton(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-777407752);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavBackButton)N(modifier,icon)29@907L43:NavBackButton.kt#sk27ji");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                function2 = ComposableSingletons$NavBackButtonKt.INSTANCE.m10876getLambda$780212353$compose_ext_playStoreRelease();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-777407752, i3, -1, "com.moneyfarm.composeext.navigation.NavBackButton (NavBackButton.kt:28)");
            }
            NavButton(modifier, function2, startRestartGroup, i3 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavBackButton$lambda$1;
                    NavBackButton$lambda$1 = NavBackButtonKt.NavBackButton$lambda$1(Modifier.this, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return NavBackButton$lambda$1;
                }
            });
        }
    }

    public static final void NavCloseButtonDefaultIcon(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-449839730);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavCloseButtonDefaultIcon)N(modifier)33@1029L88:NavBackButton.kt#sk27ji");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-449839730, i3, -1, "com.moneyfarm.composeext.navigation.NavCloseButtonDefaultIcon (NavBackButton.kt:33)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, modifier2, 0L, false, 0, startRestartGroup, HugeIcons.$stable | 48 | ((i3 << 6) & 896), 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavCloseButtonDefaultIcon$lambda$2;
                    NavCloseButtonDefaultIcon$lambda$2 = NavBackButtonKt.NavCloseButtonDefaultIcon$lambda$2(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return NavCloseButtonDefaultIcon$lambda$2;
                }
            });
        }
    }

    public static final void NavCloseButton(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1079269697);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavCloseButton)N(modifier,icon)46@1273L43:NavBackButton.kt#sk27ji");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                function2 = ComposableSingletons$NavBackButtonKt.INSTANCE.m10874getLambda$1166212328$compose_ext_playStoreRelease();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1079269697, i3, -1, "com.moneyfarm.composeext.navigation.NavCloseButton (NavBackButton.kt:45)");
            }
            NavButton(modifier, function2, startRestartGroup, i3 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavCloseButton$lambda$3;
                    NavCloseButton$lambda$3 = NavBackButtonKt.NavCloseButton$lambda$3(Modifier.this, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return NavCloseButton$lambda$3;
                }
            });
        }
    }

    private static final void NavButton(final Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        Function0 function0;
        Composer startRestartGroup = composer.startRestartGroup(2080698801);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavButton)N(modifier,icon)51@1462L7,60@1668L66:NavBackButton.kt#sk27ji");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            function22 = function2;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2080698801, i3, -1, "com.moneyfarm.composeext.navigation.NavButton (NavBackButton.kt:50)");
            }
            ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localInspectionMode);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (((Boolean) consume).booleanValue()) {
                startRestartGroup.startReplaceGroup(1130151775);
                ComposerKt.sourceInformation(startRestartGroup, "53@1518L2");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1903205837, "CC(remember):NavBackButton.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(1130179055);
                ComposerKt.sourceInformation(startRestartGroup, "55@1571L7,57@1609L47");
                ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localActivity);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
                OnBackPressedDispatcher onBackPressedDispatcher = ((ComponentActivity) consume2).getOnBackPressedDispatcher();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1903202880, "CC(remember):NavBackButton.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(onBackPressedDispatcher);
                NavBackButtonKt$NavButton$onClick$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new NavBackButtonKt$NavButton$onClick$2$1(onBackPressedDispatcher);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
                function0 = (Function0) ((KFunction) rememberedValue2);
            }
            function22 = function2;
            IconButtonKt.IconButton(function0, modifier2, false, null, function22, startRestartGroup, ((i3 << 3) & b.p) | ((i3 << 9) & 57344), 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavButton$lambda$7;
                    NavButton$lambda$7 = NavBackButtonKt.NavButton$lambda$7(Modifier.this, function22, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return NavButton$lambda$7;
                }
            });
        }
    }

    public static final void NavBackButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-308973830);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavBackButtonPreview)66@1867L62:NavBackButton.kt#sk27ji");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-308973830, i, -1, "com.moneyfarm.composeext.navigation.NavBackButtonPreview (NavBackButton.kt:66)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$NavBackButtonKt.INSTANCE.getLambda$22469238$compose_ext_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavBackButtonPreview$lambda$8;
                    NavBackButtonPreview$lambda$8 = NavBackButtonKt.NavBackButtonPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return NavBackButtonPreview$lambda$8;
                }
            });
        }
    }

    public static final void NavCloseButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-925184813);
        ComposerKt.sourceInformation(startRestartGroup, "C(NavCloseButtonPreview)75@2061L63:NavBackButton.kt#sk27ji");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925184813, i, -1, "com.moneyfarm.composeext.navigation.NavCloseButtonPreview (NavBackButton.kt:75)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$NavBackButtonKt.INSTANCE.getLambda$759615703$compose_ext_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.composeext.navigation.NavBackButtonKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavCloseButtonPreview$lambda$9;
                    NavCloseButtonPreview$lambda$9 = NavBackButtonKt.NavCloseButtonPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return NavCloseButtonPreview$lambda$9;
                }
            });
        }
    }
}
