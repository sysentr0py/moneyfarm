package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListItem.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ListItemKt {
    public static final ComposableSingletons$ListItemKt INSTANCE = new ComposableSingletons$ListItemKt();

    /* renamed from: lambda$-507730558, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f222lambda$507730558 = ComposableLambdaKt.composableLambdaInstance(-507730558, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__507730558$lambda$0;
            lambda__507730558$lambda$0 = ComposableSingletons$ListItemKt.lambda__507730558$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__507730558$lambda$0;
        }
    });

    /* renamed from: lambda$-1763626487, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f216lambda$1763626487 = ComposableLambdaKt.composableLambdaInstance(-1763626487, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1763626487$lambda$1;
            lambda__1763626487$lambda$1 = ComposableSingletons$ListItemKt.lambda__1763626487$lambda$1((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1763626487$lambda$1;
        }
    });

    /* renamed from: lambda$-1184088033, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f210lambda$1184088033 = ComposableLambdaKt.composableLambdaInstance(-1184088033, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1184088033$lambda$2;
            lambda__1184088033$lambda$2 = ComposableSingletons$ListItemKt.lambda__1184088033$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1184088033$lambda$2;
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$775028495 = ComposableLambdaKt.composableLambdaInstance(775028495, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_775028495$lambda$3;
            lambda_775028495$lambda$3 = ComposableSingletons$ListItemKt.lambda_775028495$lambda$3((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_775028495$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1725265209 = ComposableLambdaKt.composableLambdaInstance(1725265209, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1725265209$lambda$4;
            lambda_1725265209$lambda$4 = ComposableSingletons$ListItemKt.lambda_1725265209$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1725265209$lambda$4;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$310116438 = ComposableLambdaKt.composableLambdaInstance(310116438, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_310116438$lambda$5;
            lambda_310116438$lambda$5 = ComposableSingletons$ListItemKt.lambda_310116438$lambda$5((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_310116438$lambda$5;
        }
    });

    /* renamed from: lambda$-1346991819, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f211lambda$1346991819 = ComposableLambdaKt.composableLambdaInstance(-1346991819, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1346991819$lambda$6;
            lambda__1346991819$lambda$6 = ComposableSingletons$ListItemKt.lambda__1346991819$lambda$6((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1346991819$lambda$6;
        }
    });

    /* renamed from: lambda$-1860445508, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f217lambda$1860445508 = ComposableLambdaKt.composableLambdaInstance(-1860445508, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1860445508$lambda$7;
            lambda__1860445508$lambda$7 = ComposableSingletons$ListItemKt.lambda__1860445508$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1860445508$lambda$7;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1746878827 = ComposableLambdaKt.composableLambdaInstance(1746878827, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1746878827$lambda$8;
            lambda_1746878827$lambda$8 = ComposableSingletons$ListItemKt.lambda_1746878827$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1746878827$lambda$8;
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$1716701234 = ComposableLambdaKt.composableLambdaInstance(1716701234, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda23
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1716701234$lambda$9;
            lambda_1716701234$lambda$9 = ComposableSingletons$ListItemKt.lambda_1716701234$lambda$9((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1716701234$lambda$9;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$307407048 = ComposableLambdaKt.composableLambdaInstance(307407048, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_307407048$lambda$10;
            lambda_307407048$lambda$10 = ComposableSingletons$ListItemKt.lambda_307407048$lambda$10((Composer) obj, ((Integer) obj2).intValue());
            return lambda_307407048$lambda$10;
        }
    });

    /* renamed from: lambda$-807981559, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f225lambda$807981559 = ComposableLambdaKt.composableLambdaInstance(-807981559, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__807981559$lambda$11;
            lambda__807981559$lambda$11 = ComposableSingletons$ListItemKt.lambda__807981559$lambda$11((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__807981559$lambda$11;
        }
    });

    /* renamed from: lambda$-1624308642, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f214lambda$1624308642 = ComposableLambdaKt.composableLambdaInstance(-1624308642, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda31
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1624308642$lambda$12;
            lambda__1624308642$lambda$12 = ComposableSingletons$ListItemKt.lambda__1624308642$lambda$12((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1624308642$lambda$12;
        }
    });

    /* renamed from: lambda$-1954599798, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f218lambda$1954599798 = ComposableLambdaKt.composableLambdaInstance(-1954599798, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda32
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1954599798$lambda$13;
            lambda__1954599798$lambda$13 = ComposableSingletons$ListItemKt.lambda__1954599798$lambda$13((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1954599798$lambda$13;
        }
    });

    /* renamed from: lambda$-1984777391, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f219lambda$1984777391 = ComposableLambdaKt.composableLambdaInstance(-1984777391, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1984777391$lambda$14;
            lambda__1984777391$lambda$14 = ComposableSingletons$ListItemKt.lambda__1984777391$lambda$14((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1984777391$lambda$14;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$900895719 = ComposableLambdaKt.composableLambdaInstance(900895719, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda34
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_900895719$lambda$15;
            lambda_900895719$lambda$15 = ComposableSingletons$ListItemKt.lambda_900895719$lambda$15((Composer) obj, ((Integer) obj2).intValue());
            return lambda_900895719$lambda$15;
        }
    });

    /* renamed from: lambda$-1361111127, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f212lambda$1361111127 = ComposableLambdaKt.composableLambdaInstance(-1361111127, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda35
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1361111127$lambda$16;
            lambda__1361111127$lambda$16 = ComposableSingletons$ListItemKt.lambda__1361111127$lambda$16((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1361111127$lambda$16;
        }
    });

    /* renamed from: lambda$-1391288720, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f213lambda$1391288720 = ComposableLambdaKt.composableLambdaInstance(-1391288720, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda36
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1391288720$lambda$17;
            lambda__1391288720$lambda$17 = ComposableSingletons$ListItemKt.lambda__1391288720$lambda$17((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1391288720$lambda$17;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1494384390 = ComposableLambdaKt.composableLambdaInstance(1494384390, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda37
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1494384390$lambda$18;
            lambda_1494384390$lambda$18 = ComposableSingletons$ListItemKt.lambda_1494384390$lambda$18((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1494384390$lambda$18;
        }
    });

    /* renamed from: lambda$-437331300, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f221lambda$437331300 = ComposableLambdaKt.composableLambdaInstance(-437331300, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__437331300$lambda$19;
            lambda__437331300$lambda$19 = ComposableSingletons$ListItemKt.lambda__437331300$lambda$19((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__437331300$lambda$19;
        }
    });

    /* renamed from: lambda$-767622456, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f223lambda$767622456 = ComposableLambdaKt.composableLambdaInstance(-767622456, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__767622456$lambda$20;
            lambda__767622456$lambda$20 = ComposableSingletons$ListItemKt.lambda__767622456$lambda$20((Composer) obj, ((Integer) obj2).intValue());
            return lambda__767622456$lambda$20;
        }
    });

    /* renamed from: lambda$-797800049, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f224lambda$797800049 = ComposableLambdaKt.composableLambdaInstance(-797800049, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__797800049$lambda$21;
            lambda__797800049$lambda$21 = ComposableSingletons$ListItemKt.lambda__797800049$lambda$21((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__797800049$lambda$21;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$156157371 = ComposableLambdaKt.composableLambdaInstance(156157371, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_156157371$lambda$22;
            lambda_156157371$lambda$22 = ComposableSingletons$ListItemKt.lambda_156157371$lambda$22((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_156157371$lambda$22;
        }
    });

    /* renamed from: lambda$-174133785, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f215lambda$174133785 = ComposableLambdaKt.composableLambdaInstance(-174133785, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__174133785$lambda$23;
            lambda__174133785$lambda$23 = ComposableSingletons$ListItemKt.lambda__174133785$lambda$23((Composer) obj, ((Integer) obj2).intValue());
            return lambda__174133785$lambda$23;
        }
    });

    /* renamed from: lambda$-204311378, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f220lambda$204311378 = ComposableLambdaKt.composableLambdaInstance(-204311378, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__204311378$lambda$25;
            lambda__204311378$lambda$25 = ComposableSingletons$ListItemKt.lambda__204311378$lambda$25((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__204311378$lambda$25;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$419354886 = ComposableLambdaKt.composableLambdaInstance(419354886, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_419354886$lambda$26;
            lambda_419354886$lambda$26 = ComposableSingletons$ListItemKt.lambda_419354886$lambda$26((Composer) obj, ((Integer) obj2).intValue());
            return lambda_419354886$lambda$26;
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$389177293 = ComposableLambdaKt.composableLambdaInstance(389177293, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_389177293$lambda$27;
            lambda_389177293$lambda$27 = ComposableSingletons$ListItemKt.lambda_389177293$lambda$27((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_389177293$lambda$27;
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1343134713 = ComposableLambdaKt.composableLambdaInstance(1343134713, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1343134713$lambda$28;
            lambda_1343134713$lambda$28 = ComposableSingletons$ListItemKt.lambda_1343134713$lambda$28((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1343134713$lambda$28;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1835378624 = ComposableLambdaKt.composableLambdaInstance(1835378624, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1835378624$lambda$29;
            lambda_1835378624$lambda$29 = ComposableSingletons$ListItemKt.lambda_1835378624$lambda$29((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1835378624$lambda$29;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1209346902 = ComposableLambdaKt.composableLambdaInstance(1209346902, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1209346902$lambda$45;
            lambda_1209346902$lambda$45 = ComposableSingletons$ListItemKt.lambda_1209346902$lambda$45((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1209346902$lambda$45;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1269557786 = ComposableLambdaKt.composableLambdaInstance(1269557786, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1269557786$lambda$46;
            lambda_1269557786$lambda$46 = ComposableSingletons$ListItemKt.lambda_1269557786$lambda$46((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1269557786$lambda$46;
        }
    });

    /* renamed from: getLambda$-1184088033$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11627getLambda$1184088033$designSystem_playStoreRelease() {
        return f210lambda$1184088033;
    }

    /* renamed from: getLambda$-1346991819$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11628getLambda$1346991819$designSystem_playStoreRelease() {
        return f211lambda$1346991819;
    }

    /* renamed from: getLambda$-1361111127$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11629getLambda$1361111127$designSystem_playStoreRelease() {
        return f212lambda$1361111127;
    }

    /* renamed from: getLambda$-1391288720$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11630getLambda$1391288720$designSystem_playStoreRelease() {
        return f213lambda$1391288720;
    }

    /* renamed from: getLambda$-1624308642$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11631getLambda$1624308642$designSystem_playStoreRelease() {
        return f214lambda$1624308642;
    }

    /* renamed from: getLambda$-174133785$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11632getLambda$174133785$designSystem_playStoreRelease() {
        return f215lambda$174133785;
    }

    /* renamed from: getLambda$-1763626487$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11633getLambda$1763626487$designSystem_playStoreRelease() {
        return f216lambda$1763626487;
    }

    /* renamed from: getLambda$-1860445508$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11634getLambda$1860445508$designSystem_playStoreRelease() {
        return f217lambda$1860445508;
    }

    /* renamed from: getLambda$-1954599798$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11635getLambda$1954599798$designSystem_playStoreRelease() {
        return f218lambda$1954599798;
    }

    /* renamed from: getLambda$-1984777391$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11636getLambda$1984777391$designSystem_playStoreRelease() {
        return f219lambda$1984777391;
    }

    /* renamed from: getLambda$-204311378$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11637getLambda$204311378$designSystem_playStoreRelease() {
        return f220lambda$204311378;
    }

    /* renamed from: getLambda$-437331300$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11638getLambda$437331300$designSystem_playStoreRelease() {
        return f221lambda$437331300;
    }

    /* renamed from: getLambda$-507730558$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11639getLambda$507730558$designSystem_playStoreRelease() {
        return f222lambda$507730558;
    }

    /* renamed from: getLambda$-767622456$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11640getLambda$767622456$designSystem_playStoreRelease() {
        return f223lambda$767622456;
    }

    /* renamed from: getLambda$-797800049$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11641getLambda$797800049$designSystem_playStoreRelease() {
        return f224lambda$797800049;
    }

    /* renamed from: getLambda$-807981559$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m11642getLambda$807981559$designSystem_playStoreRelease() {
        return f225lambda$807981559;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1209346902$designSystem_playStoreRelease() {
        return lambda$1209346902;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1269557786$designSystem_playStoreRelease() {
        return lambda$1269557786;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1343134713$designSystem_playStoreRelease() {
        return lambda$1343134713;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1494384390$designSystem_playStoreRelease() {
        return lambda$1494384390;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$156157371$designSystem_playStoreRelease() {
        return lambda$156157371;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$1716701234$designSystem_playStoreRelease() {
        return lambda$1716701234;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1725265209$designSystem_playStoreRelease() {
        return lambda$1725265209;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1746878827$designSystem_playStoreRelease() {
        return lambda$1746878827;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1835378624$designSystem_playStoreRelease() {
        return lambda$1835378624;
    }

    public final Function2<Composer, Integer, Unit> getLambda$307407048$designSystem_playStoreRelease() {
        return lambda$307407048;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$310116438$designSystem_playStoreRelease() {
        return lambda$310116438;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$389177293$designSystem_playStoreRelease() {
        return lambda$389177293;
    }

    public final Function2<Composer, Integer, Unit> getLambda$419354886$designSystem_playStoreRelease() {
        return lambda$419354886;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$775028495$designSystem_playStoreRelease() {
        return lambda$775028495;
    }

    public final Function2<Composer, Integer, Unit> getLambda$900895719$designSystem_playStoreRelease() {
        return lambda$900895719;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1269557786$lambda$46(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C220@9120L4584:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1269557786, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1269557786.<anonymous> (ListItem.kt:220)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1209346902, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1209346902$lambda$45(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C221@9138L4560:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1209346902, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1209346902.<anonymous> (ListItem.kt:221)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1046843166, "C226@9366L3,224@9239L1162,255@10539L3,253@10414L954,280@11488L3,278@11381L404,292@11905L3,290@11798L460,305@12378L3,303@12271L416,317@12807L3,315@12700L422,329@13242L3,327@13135L553:ListItem.kt#o4hur0");
            Function2<Composer, Integer, Unit> function2 = f222lambda$507730558;
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587958845, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda24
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
            ListItemKt.ListItem(function2, ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), f216lambda$1763626487, f210lambda$1184088033, lambda$310116438, f211lambda$1346991819, f217lambda$1860445508, false, composer, 1797510, 128);
            Function2<Composer, Integer, Unit> function22 = lambda$1746878827;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587921309, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda25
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
            ListItemKt.ListItem(function22, ClickableKt.m687clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) rememberedValue2, 15, null), lambda$1716701234, lambda$307407048, null, f214lambda$1624308642, null, false, composer, 224646, 192);
            Function2<Composer, Integer, Unit> function23 = f218lambda$1954599798;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587890941, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda26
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
            ListItemKt.ListItem(function23, ClickableKt.m687clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) rememberedValue3, 15, null), f219lambda$1984777391, lambda$900895719, null, null, null, true, composer, 12586374, b.p);
            Function2<Composer, Integer, Unit> function24 = f212lambda$1361111127;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587877597, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListItemKt.ListItem(function24, ClickableKt.m687clickableoSLSa3U$default(companion4, false, null, null, null, (Function0) rememberedValue4, 15, null), f213lambda$1391288720, lambda$1494384390, null, f221lambda$437331300, null, true, composer, 12782982, 80);
            Function2<Composer, Integer, Unit> function25 = f223lambda$767622456;
            Modifier.Companion companion5 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587862461, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListItemKt.ListItem(function25, ClickableKt.m687clickableoSLSa3U$default(companion5, false, null, null, null, (Function0) rememberedValue5, 15, null), f224lambda$797800049, null, null, lambda$156157371, null, true, composer, 12779910, 88);
            Function2<Composer, Integer, Unit> function26 = f215lambda$174133785;
            Modifier.Companion companion6 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587848733, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListItemKt.ListItem(function26, ClickableKt.m687clickableoSLSa3U$default(companion6, false, null, null, null, (Function0) rememberedValue6, 15, null), f220lambda$204311378, null, null, null, null, false, composer, 390, 248);
            Function2<Composer, Integer, Unit> function27 = lambda$419354886;
            Modifier.Companion companion7 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -587834813, "CC(remember):ListItem.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ListItemKt.ListItem(function27, ClickableKt.m687clickableoSLSa3U$default(companion7, false, null, null, null, (Function0) rememberedValue7, 15, null), lambda$389177293, null, null, lambda$1343134713, lambda$1835378624, true, composer, 14352774, 24);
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
    public static final Unit lambda__507730558$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C225@9275L41:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-507730558, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-507730558.<anonymous> (ListItem.kt:225)");
            }
            TextKt.m2626Text4IGK_g("420,69€dh1hddu1hd1092hdd1h8d12hd0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1763626487$lambda$1(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C229@9457L63,228@9416L240:ListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i |= composer.changed(ListItem) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1763626487, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1763626487.<anonymous> (ListItem.kt:228)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_markdown_list_item_biscotto, composer, 0), (String) null, ListItem.matchParentSize(Modifier.INSTANCE), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, MenuKt.InTransitionDuration);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1184088033$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C234@9702L41:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1184088033, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1184088033.<anonymous> (ListItem.kt:234)");
            }
            TextKt.m2626Text4IGK_g("420,69€dh1hddu1hd1092hdd1h8d12hd0", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_310116438$lambda$5(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C236@9798L373:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(310116438, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$310116438.<anonymous> (ListItem.kt:236)");
            }
            MfTag.INSTANCE.WithText(MfTag.Style.Esg, null, lambda$775028495, lambda$1725265209, composer, 28038, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_775028495$lambda$3(BoxScope WithText, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(WithText, "$this$WithText");
        ComposerKt.sourceInformation(composer, "C239@9918L145:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(775028495, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$775028495.<anonymous> (ListItem.kt:239)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("leaf-03"), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1725265209$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C245@10138L11:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1725265209, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1725265209.<anonymous> (ListItem.kt:245)");
            }
            TextKt.m2626Text4IGK_g("ESG", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1346991819$lambda$6(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C248@10223L25:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1346991819, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1346991819.<anonymous> (ListItem.kt:248)");
            }
            TextKt.m2626Text4IGK_g("ETF • Commodities", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1860445508$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C250@10342L6,250@10304L65:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1860445508, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1860445508.<anonymous> (ListItem.kt:250)");
            }
            TextKt.m2626Text4IGK_g("↑0.03%", (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12664getPositive0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1746878827$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C254@10450L39:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1746878827, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1746878827.<anonymous> (ListItem.kt:254)");
            }
            TextKt.m2626Text4IGK_g("MSCI Ottoman Empire Dist aaa aa", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1716701234$lambda$9(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C259@10689L63,257@10589L236:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716701234, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1716701234.<anonymous> (ListItem.kt:257)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_markdown_list_item_biscotto, composer, 0), (String) null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_307407048$lambda$10(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C263@10871L13:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(307407048, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$307407048.<anonymous> (ListItem.kt:263)");
            }
            TextKt.m2626Text4IGK_g("0,00€", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1624308642$lambda$12(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C266@10975L315,275@11311L25:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624308642, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1624308642.<anonymous> (ListItem.kt:266)");
            }
            MfTag.INSTANCE.IconOnly(MfTag.Style.Tip, null, f225lambda$807981559, composer, 3462, 2);
            TextKt.m2626Text4IGK_g("ETF • Commodities", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__807981559$lambda$11(BoxScope IconOnly, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(IconOnly, "$this$IconOnly");
        ComposerKt.sourceInformation(composer, "C269@11095L147:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-807981559, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-807981559.<anonymous> (ListItem.kt:269)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("gift-card"), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1954599798$lambda$13(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C279@11417L21:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1954599798, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1954599798.<anonymous> (ListItem.kt:279)");
            }
            TextKt.m2626Text4IGK_g("Disinvestment", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1984777391$lambda$14(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C282@11538L139:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1984777391, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1984777391.<anonymous> (ListItem.kt:282)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, 0.0f, 0L, false, 0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_900895719$lambda$15(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C287@11723L14:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900895719, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$900895719.<anonymous> (ListItem.kt:287)");
            }
            TextKt.m2626Text4IGK_g("55,00€", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1361111127$lambda$16(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C291@11834L21:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1361111127, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1361111127.<anonymous> (ListItem.kt:291)");
            }
            TextKt.m2626Text4IGK_g("Disinvestment", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1391288720$lambda$17(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C294@11955L139:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1391288720, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-1391288720.<anonymous> (ListItem.kt:294)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, 0.0f, 0L, false, 0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1494384390$lambda$18(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C299@12140L14:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1494384390, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1494384390.<anonymous> (ListItem.kt:299)");
            }
            TextKt.m2626Text4IGK_g("55,00€", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__437331300$lambda$19(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C300@12190L20:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-437331300, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-437331300.<anonymous> (ListItem.kt:300)");
            }
            TextKt.m2626Text4IGK_g("XO portfolio", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__767622456$lambda$20(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C304@12307L21:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-767622456, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-767622456.<anonymous> (ListItem.kt:304)");
            }
            TextKt.m2626Text4IGK_g("Disinvestment", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__797800049$lambda$21(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C307@12428L139:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-797800049, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-797800049.<anonymous> (ListItem.kt:307)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, 0.0f, 0L, false, 0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_156157371$lambda$22(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C312@12619L20:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(156157371, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$156157371.<anonymous> (ListItem.kt:312)");
            }
            TextKt.m2626Text4IGK_g("XO portfolio", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__174133785$lambda$23(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C316@12736L21:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-174133785, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-174133785.<anonymous> (ListItem.kt:316)");
            }
            TextKt.m2626Text4IGK_g("Disinvestment", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__204311378$lambda$25(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C319@12857L233:ListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i |= composer.changed(ListItem) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-204311378, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$-204311378.<anonymous> (ListItem.kt:319)");
            }
            Modifier align = ListItem.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, align);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1717973156, "C320@12921L147:ListItem.kt#o4hur0");
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, false, 0, composer, 48, 60);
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
    public static final Unit lambda_419354886$lambda$26(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C328@13171L21:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(419354886, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$419354886.<anonymous> (ListItem.kt:328)");
            }
            TextKt.m2626Text4IGK_g("Disinvestment", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_389177293$lambda$27(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C331@13292L139:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(389177293, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$389177293.<anonymous> (ListItem.kt:331)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("money-remove-01"), null, null, 0L, 0.0f, 0L, false, 0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1343134713$lambda$28(RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C336@13483L20:ListItem.kt#o4hur0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1343134713, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1343134713.<anonymous> (ListItem.kt:336)");
            }
            TextKt.m2626Text4IGK_g("XO portfolio", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1835378624$lambda$29(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C338@13597L6,338@13559L65:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1835378624, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ListItemKt.lambda$1835378624.<anonymous> (ListItem.kt:338)");
            }
            TextKt.m2626Text4IGK_g("↑0.03%", (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12664getPositive0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
