package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccountBoxKt;
import androidx.compose.material.icons.filled.AccountCircleKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfChipGroup.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfChipGroupKt {
    public static final ComposableSingletons$MfChipGroupKt INSTANCE = new ComposableSingletons$MfChipGroupKt();

    /* renamed from: lambda$-2066434306, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f241lambda$2066434306 = ComposableLambdaKt.composableLambdaInstance(-2066434306, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2066434306$lambda$8;
            lambda__2066434306$lambda$8 = ComposableSingletons$MfChipGroupKt.lambda__2066434306$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2066434306$lambda$8;
        }
    });

    /* renamed from: lambda$-102052670, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f238lambda$102052670 = ComposableLambdaKt.composableLambdaInstance(-102052670, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__102052670$lambda$9;
            lambda__102052670$lambda$9 = ComposableSingletons$MfChipGroupKt.lambda__102052670$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__102052670$lambda$9;
        }
    });

    /* renamed from: lambda$-560265833, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f242lambda$560265833 = ComposableLambdaKt.composableLambdaInstance(-560265833, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__560265833$lambda$15;
            lambda__560265833$lambda$15 = ComposableSingletons$MfChipGroupKt.lambda__560265833$lambda$15((Composer) obj, ((Integer) obj2).intValue());
            return lambda__560265833$lambda$15;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2135500627 = ComposableLambdaKt.composableLambdaInstance(2135500627, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2135500627$lambda$16;
            lambda_2135500627$lambda$16 = ComposableSingletons$MfChipGroupKt.lambda_2135500627$lambda$16((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2135500627$lambda$16;
        }
    });

    /* renamed from: lambda$-1221587435, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f240lambda$1221587435 = ComposableLambdaKt.composableLambdaInstance(-1221587435, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1221587435$lambda$17;
            lambda__1221587435$lambda$17 = ComposableSingletons$MfChipGroupKt.lambda__1221587435$lambda$17((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1221587435$lambda$17;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$233838412 = ComposableLambdaKt.composableLambdaInstance(233838412, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_233838412$lambda$18;
            lambda_233838412$lambda$18 = ComposableSingletons$MfChipGroupKt.lambda_233838412$lambda$18((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_233838412$lambda$18;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1452118029 = ComposableLambdaKt.composableLambdaInstance(1452118029, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1452118029$lambda$19;
            lambda_1452118029$lambda$19 = ComposableSingletons$MfChipGroupKt.lambda_1452118029$lambda$19((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1452118029$lambda$19;
        }
    });

    /* renamed from: lambda$-1106908831, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f239lambda$1106908831 = ComposableLambdaKt.composableLambdaInstance(-1106908831, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1106908831$lambda$27;
            lambda__1106908831$lambda$27 = ComposableSingletons$MfChipGroupKt.lambda__1106908831$lambda$27((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1106908831$lambda$27;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$759628573 = ComposableLambdaKt.composableLambdaInstance(759628573, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_759628573$lambda$28;
            lambda_759628573$lambda$28 = ComposableSingletons$MfChipGroupKt.lambda_759628573$lambda$28((Composer) obj, ((Integer) obj2).intValue());
            return lambda_759628573$lambda$28;
        }
    });

    /* renamed from: getLambda$-102052670$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11670getLambda$102052670$designSystem_playStoreRelease() {
        return f238lambda$102052670;
    }

    /* renamed from: getLambda$-1106908831$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11671getLambda$1106908831$designSystem_playStoreRelease() {
        return f239lambda$1106908831;
    }

    /* renamed from: getLambda$-1221587435$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11672getLambda$1221587435$designSystem_playStoreRelease() {
        return f240lambda$1221587435;
    }

    /* renamed from: getLambda$-2066434306$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11673getLambda$2066434306$designSystem_playStoreRelease() {
        return f241lambda$2066434306;
    }

    /* renamed from: getLambda$-560265833$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11674getLambda$560265833$designSystem_playStoreRelease() {
        return f242lambda$560265833;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1452118029$designSystem_playStoreRelease() {
        return lambda$1452118029;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2135500627$designSystem_playStoreRelease() {
        return lambda$2135500627;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$233838412$designSystem_playStoreRelease() {
        return lambda$233838412;
    }

    public final Function2<Composer, Integer, Unit> getLambda$759628573$designSystem_playStoreRelease() {
        return lambda$759628573;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__102052670$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@4188L982:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102052670, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-102052670.<anonymous> (MfChipGroup.kt:103)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f241lambda$2066434306, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2066434306$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@4218L344,112@4587L33,117@4784L380,114@4630L534:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2066434306, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-2066434306.<anonymous> (MfChipGroup.kt:104)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1568476266, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.mutableStateListOf(new MfChipGroupItem("Account", AccountCircleKt.getAccountCircle(Icons.INSTANCE.getDefault()), false, 4, null), new MfChipGroupItem("Email", EmailKt.getEmail(Icons.INSTANCE.getDefault()), false, 4, null), new MfChipGroupItem("Home", HomeKt.getHome(Icons.INSTANCE.getDefault()), false, 4, null), new MfChipGroupItem("Person", PersonKt.getPerson(Icons.INSTANCE.getDefault()), false));
                composer.updateRememberedValue(rememberedValue);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1568464769, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
                composer.updateRememberedValue(rememberedValue2);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1568458118, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__2066434306$lambda$8$lambda$7$lambda$6;
                        lambda__2066434306$lambda$8$lambda$7$lambda$6 = ComposableSingletons$MfChipGroupKt.lambda__2066434306$lambda$8$lambda$7$lambda$6(SnapshotStateList.this, mutableIntState, (LazyListScope) obj);
                        return lambda__2066434306$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChipGroup(m1223paddingVpY3zN4$default, m1214PaddingValues0680j_4, (Function1) rememberedValue3, composer, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int lambda__2066434306$lambda$8$lambda$2(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2066434306$lambda$8$lambda$7$lambda$6(SnapshotStateList snapshotStateList, final MutableIntState mutableIntState, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        final SnapshotStateList snapshotStateList2 = snapshotStateList;
        MfChipGroup.items(snapshotStateList2.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda__2066434306$lambda$8$lambda$7$lambda$6$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                snapshotStateList2.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda__2066434306$lambda$8$lambda$7$lambda$6$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                int i3;
                int lambda__2066434306$lambda$8$lambda$2;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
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
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final MfChipGroupItem mfChipGroupItem = (MfChipGroupItem) snapshotStateList2.get(i);
                composer.startReplaceGroup(-1146738093);
                ComposerKt.sourceInformation(composer, "CN(index,it)*123@5021L44,124@5084L56,119@4849L291:MfChipGroup.kt#o4hur0");
                lambda__2066434306$lambda$8$lambda$2 = ComposableSingletons$MfChipGroupKt.lambda__2066434306$lambda$8$lambda$2(mutableIntState);
                boolean z = i == lambda__2066434306$lambda$8$lambda$2;
                int i4 = i3;
                String label = mfChipGroupItem.getLabel();
                boolean enabled = mfChipGroupItem.getEnabled();
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1651836911, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda$-2066434306$1$1$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope MfChip, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
                        ComposerKt.sourceInformation(composer2, "C123@5023L40:MfChipGroup.kt#o4hur0");
                        if (!composer2.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1651836911, i5, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-2066434306.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MfChipGroup.kt:123)");
                        }
                        IconKt.m2431Iconww6aTOc(MfChipGroupItem.this.getIcon(), (String) null, (Modifier) null, 0L, composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -591173595, "CC(remember):MfChipGroup.kt#9igjgp");
                boolean z2 = (((i4 & b.p) ^ 48) > 32 && composer.changed(i)) || (i4 & 48) == 32;
                Object rememberedValue = composer.rememberedValue();
                if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableIntState mutableIntState2 = mutableIntState;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda$-2066434306$1$1$1$1$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableIntState2.setIntValue(i);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MfChipGroupKt.MfChip(z, label, null, enabled, rememberComposableLambda, (Function0) rememberedValue, composer, 24576, 4);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2135500627$lambda$16(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C135@5277L986:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2135500627, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$2135500627.<anonymous> (MfChipGroup.kt:135)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f242lambda$560265833, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__560265833$lambda$15(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5307L381,148@5852L405,145@5698L559:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-560265833, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-560265833.<anonymous> (MfChipGroup.kt:136)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1544552428, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.mutableStateListOf(new MfChipGroupMultiItem("Account", AccountCircleKt.getAccountCircle(Icons.INSTANCE.getDefault()), false, false, 12, null), new MfChipGroupMultiItem("Email", EmailKt.getEmail(Icons.INSTANCE.getDefault()), false, true, 4, null), new MfChipGroupMultiItem("Home", HomeKt.getHome(Icons.INSTANCE.getDefault()), false, false, 12, null), new MfChipGroupMultiItem("Person", PersonKt.getPerson(Icons.INSTANCE.getDefault()), false, false, 8, null));
                composer.updateRememberedValue(rememberedValue);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1544534964, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__560265833$lambda$15$lambda$14$lambda$13;
                        lambda__560265833$lambda$15$lambda$14$lambda$13 = ComposableSingletons$MfChipGroupKt.lambda__560265833$lambda$15$lambda$14$lambda$13(SnapshotStateList.this, (LazyListScope) obj);
                        return lambda__560265833$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChipGroup(m1223paddingVpY3zN4$default, m1214PaddingValues0680j_4, (Function1) rememberedValue2, composer, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__560265833$lambda$15$lambda$14$lambda$13(final SnapshotStateList snapshotStateList, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        final SnapshotStateList snapshotStateList2 = snapshotStateList;
        MfChipGroup.items(snapshotStateList2.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda__560265833$lambda$15$lambda$14$lambda$13$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                snapshotStateList2.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda__560265833$lambda$15$lambda$14$lambda$13$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z = true;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final MfChipGroupMultiItem mfChipGroupMultiItem = (MfChipGroupMultiItem) snapshotStateList2.get(i);
                composer.startReplaceGroup(-311916024);
                ComposerKt.sourceInformation(composer, "CN(index,it)*154@6083L44,155@6146L87,150@5917L316:MfChipGroup.kt#o4hur0");
                boolean selected = mfChipGroupMultiItem.getSelected();
                String label = mfChipGroupMultiItem.getLabel();
                boolean enabled = mfChipGroupMultiItem.getEnabled();
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(958974209, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda$-560265833$1$1$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope MfChip, Composer composer2, int i4) {
                        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
                        ComposerKt.sourceInformation(composer2, "C154@6085L40:MfChipGroup.kt#o4hur0");
                        if (!composer2.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(958974209, i4, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-560265833.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MfChipGroup.kt:154)");
                        }
                        IconKt.m2431Iconww6aTOc(MfChipGroupMultiItem.this.getIcon(), (String) null, (Modifier) null, 0L, composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1811170026, "CC(remember):MfChipGroup.kt#9igjgp");
                if ((((i3 & b.p) ^ 48) <= 32 || !composer.changed(i)) && (i3 & 48) != 32) {
                    z = false;
                }
                boolean changed = composer.changed(mfChipGroupMultiItem) | z;
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final SnapshotStateList snapshotStateList3 = snapshotStateList;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$lambda$-560265833$1$1$1$1$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            snapshotStateList3.set(i, MfChipGroupMultiItem.copy$default(mfChipGroupMultiItem, null, null, false, !r2.getSelected(), 7, null));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MfChipGroupKt.MfChip(selected, label, null, enabled, rememberComposableLambda, (Function0) rememberedValue, composer, 24576, 4);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_759628573$lambda$28(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@6349L917:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(759628573, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$759628573.<anonymous> (MfChipGroup.kt:166)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f239lambda$1106908831, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1106908831$lambda$27(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@6367L893:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1106908831, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-1106908831.<anonymous> (MfChipGroup.kt:167)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 186279934, "C177@6752L2,171@6532L222,184@6985L2,178@6767L220,192@7248L2,185@7000L250:MfChipGroup.kt#o4hur0");
            Function3<RowScope, Composer, Integer, Unit> function3 = f240lambda$1221587435;
            ComposerKt.sourceInformationMarkerStart(composer, -1102363303, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(true, "A chip", null, false, function3, (Function0) rememberedValue, composer, 221238, 12);
            Function3<RowScope, Composer, Integer, Unit> function32 = lambda$233838412;
            ComposerKt.sourceInformationMarkerStart(composer, -1102355847, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(false, "A chip", null, false, function32, (Function0) rememberedValue2, composer, 221238, 12);
            Function3<RowScope, Composer, Integer, Unit> function33 = lambda$1452118029;
            ComposerKt.sourceInformationMarkerStart(composer, -1102347431, "CC(remember):MfChipGroup.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(false, "A chip", null, false, function33, (Function0) rememberedValue3, composer, 224310, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1221587435$lambda$17(RowScope MfChip, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
        ComposerKt.sourceInformation(composer, "C175@6659L60:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1221587435, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$-1221587435.<anonymous> (MfChipGroup.kt:175)");
            }
            IconKt.m2431Iconww6aTOc(AccountCircleKt.getAccountCircle(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_233838412$lambda$18(RowScope MfChip, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
        ComposerKt.sourceInformation(composer, "C182@6895L57:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(233838412, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$233838412.<anonymous> (MfChipGroup.kt:182)");
            }
            IconKt.m2431Iconww6aTOc(AccountBoxKt.getAccountBox(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1452118029$lambda$19(RowScope MfChip, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfChip, "$this$MfChip");
        ComposerKt.sourceInformation(composer, "C190@7161L54:MfChipGroup.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1452118029, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfChipGroupKt.lambda$1452118029.<anonymous> (MfChipGroup.kt:190)");
            }
            IconKt.m2431Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
