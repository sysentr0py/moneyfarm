package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoMediumCard.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aV\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0015"}, d2 = {"InfoMediumCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "description", "bulletPoints", "", "Lcom/moneyfarm/ds/composables/BulletPointItem;", "illustration", "", "cta", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "InfoMediumCard_preview", "(Landroidx/compose/runtime/Composer;I)V", "InfoMediumCard_linkCta_preview", "InfoMediumCard_buttonCta_preview", "InfoMediumCard_noBullets_preview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoMediumCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard$lambda$7(Modifier modifier, String str, String str2, List list, Integer num, Function2 function2, int i, int i2, Composer composer, int i3) {
        InfoMediumCard(modifier, str, str2, list, num, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_buttonCta_preview$lambda$13(int i, Composer composer, int i2) {
        InfoMediumCard_buttonCta_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_linkCta_preview$lambda$11(int i, Composer composer, int i2) {
        InfoMediumCard_linkCta_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_noBullets_preview$lambda$14(int i, Composer composer, int i2) {
        InfoMediumCard_noBullets_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_preview$lambda$9(int i, Composer composer, int i2) {
        InfoMediumCard_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoMediumCard(Modifier modifier, final String title, final String description, final List<BulletPointItem> bulletPoints, final Integer num, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Integer num2;
        Function2<? super Composer, ? super Integer, Unit> function22;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(bulletPoints, "bulletPoints");
        Composer startRestartGroup = composer.startRestartGroup(69676485);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoMediumCard)N(modifier,title,description,bulletPoints,illustration,cta)28@1170L1644,23@1020L1794:InfoMediumCard.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(description) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(bulletPoints) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            num2 = num;
            i3 |= startRestartGroup.changed(num2) ? 16384 : 8192;
        } else {
            num2 = num;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            function22 = function2;
            i3 |= startRestartGroup.changedInstance(function22) ? 131072 : 65536;
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                function23 = function22;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (i5 != 0) {
                    function22 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(69676485, i3, -1, "com.moneyfarm.ds.composables.InfoMediumCard (InfoMediumCard.kt:22)");
                }
                final Integer num3 = num2;
                final Function2<? super Composer, ? super Integer, Unit> function24 = function22;
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(modifier4, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1901375543, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoMediumCard$lambda$6;
                        InfoMediumCard$lambda$6 = InfoMediumCardKt.InfoMediumCard$lambda$6(title, description, bulletPoints, function24, num3, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoMediumCard$lambda$6;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function23 = function24;
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoMediumCard$lambda$7;
                        InfoMediumCard$lambda$7 = InfoMediumCardKt.InfoMediumCard$lambda$7(Modifier.this, title, description, bulletPoints, num, function23, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoMediumCard$lambda$7;
                    }
                });
                return;
            }
            return;
        }
        function22 = function2;
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard$lambda$6(String str, String str2, List list, Function2 function2, Integer num, Composer composer, int i) {
        int i2;
        ComposerKt.sourceInformation(composer, "C29@1180L1628:InfoMediumCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1901375543, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard.<anonymous> (InfoMediumCard.kt:29)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1916982511, "C37@1459L10,38@1513L6,33@1287L265,44@1743L10,45@1800L6,40@1565L274:InfoMediumCard.kt#o4hur0");
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getH6(), composer, 48, 0, 65528);
            TextKt.m2626Text4IGK_g(str2, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody2(), composer, 48, 0, 65528);
            Composer composer2 = composer;
            if (list.isEmpty()) {
                i2 = 0;
                composer2.startReplaceGroup(1915657973);
            } else {
                composer2.startReplaceGroup(1917552414);
                ComposerKt.sourceInformation(composer2, "48@1901L791");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                i2 = 0;
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 514346835, "C53@2094L282:InfoMediumCard.kt#o4hur0");
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, weight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1110321001, "C:InfoMediumCard.kt#o4hur0");
                composer2.startReplaceGroup(-379824787);
                ComposerKt.sourceInformation(composer2, "*58@2285L43");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BulletPointItem bulletPointItem = (BulletPointItem) it.next();
                    BulletPointKt.m11395BulletPoint3IgeMak(bulletPointItem.getIcon(), 0L, bulletPointItem.getText(), composer2, 0, 2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (num == null) {
                    composer2.startReplaceGroup(514651470);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(514651471);
                    ComposerKt.sourceInformation(composer2, "*64@2547L24,62@2441L211");
                    ImageKt.Image(PainterResources_androidKt.painterResource(num.intValue(), composer2, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(70)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
                    composer2 = composer;
                    Unit unit = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            if (function2 == null) {
                composer2.startReplaceGroup(1918363466);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1918363467);
                ComposerKt.sourceInformation(composer2, "*71@2746L10,72@2776L8");
                SpacersKt.Spacer16(composer2, i2);
                function2.invoke(composer2, Integer.valueOf(i2));
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InfoMediumCard_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-907629227);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoMediumCard_preview)90@3113L270,90@3098L285:InfoMediumCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-907629227, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_preview (InfoMediumCard.kt:84)");
            }
            final BulletPointItem bulletPointItem = new BulletPointItem(HugeIcons.INSTANCE.getIcon("tick-02"), "Now that's a good point!");
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1992214831, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_preview$lambda$8;
                    InfoMediumCard_preview$lambda$8 = InfoMediumCardKt.InfoMediumCard_preview$lambda$8(BulletPointItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_preview$lambda$8;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_preview$lambda$9;
                    InfoMediumCard_preview$lambda$9 = InfoMediumCardKt.InfoMediumCard_preview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_preview$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_preview$lambda$8(BulletPointItem bulletPointItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@3123L254:InfoMediumCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1992214831, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_preview.<anonymous> (InfoMediumCard.kt:91)");
            }
            InfoMediumCard(null, "Title", "Description", CollectionsKt.listOf((Object[]) new BulletPointItem[]{bulletPointItem, bulletPointItem, bulletPointItem}), Integer.valueOf(R.drawable.ic_markdown_list_item_biscotto), ComposableSingletons$InfoMediumCardKt.INSTANCE.getLambda$1858883308$designSystem_playStoreRelease(), composer, 197040, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InfoMediumCard_linkCta_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1269388684);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoMediumCard_linkCta_preview)112@3690L343,112@3675L358:InfoMediumCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1269388684, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_linkCta_preview (InfoMediumCard.kt:106)");
            }
            final BulletPointItem bulletPointItem = new BulletPointItem(HugeIcons.INSTANCE.getIcon("tick-02"), "Now that's a good point!");
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2121227512, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_linkCta_preview$lambda$10;
                    InfoMediumCard_linkCta_preview$lambda$10 = InfoMediumCardKt.InfoMediumCard_linkCta_preview$lambda$10(BulletPointItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_linkCta_preview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_linkCta_preview$lambda$11;
                    InfoMediumCard_linkCta_preview$lambda$11 = InfoMediumCardKt.InfoMediumCard_linkCta_preview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_linkCta_preview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_linkCta_preview$lambda$10(BulletPointItem bulletPointItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C113@3700L327:InfoMediumCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2121227512, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_linkCta_preview.<anonymous> (InfoMediumCard.kt:113)");
            }
            InfoMediumCard(null, "Title", "Description", CollectionsKt.listOf((Object[]) new BulletPointItem[]{bulletPointItem, bulletPointItem, bulletPointItem}), Integer.valueOf(R.drawable.ic_markdown_list_item_biscotto), ComposableSingletons$InfoMediumCardKt.INSTANCE.m11587getLambda$1178898397$designSystem_playStoreRelease(), composer, 197040, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InfoMediumCard_buttonCta_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-416658220);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoMediumCard_buttonCta_preview)136@4342L319,136@4327L334:InfoMediumCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-416658220, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_buttonCta_preview (InfoMediumCard.kt:130)");
            }
            final BulletPointItem bulletPointItem = new BulletPointItem(HugeIcons.INSTANCE.getIcon("tick-02"), "Now that's a good point!");
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081355088, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_buttonCta_preview$lambda$12;
                    InfoMediumCard_buttonCta_preview$lambda$12 = InfoMediumCardKt.InfoMediumCard_buttonCta_preview$lambda$12(BulletPointItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_buttonCta_preview$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_buttonCta_preview$lambda$13;
                    InfoMediumCard_buttonCta_preview$lambda$13 = InfoMediumCardKt.InfoMediumCard_buttonCta_preview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_buttonCta_preview$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoMediumCard_buttonCta_preview$lambda$12(BulletPointItem bulletPointItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@4352L303:InfoMediumCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1081355088, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_buttonCta_preview.<anonymous> (InfoMediumCard.kt:137)");
            }
            InfoMediumCard(null, "Title", "Description", CollectionsKt.listOf((Object[]) new BulletPointItem[]{bulletPointItem, bulletPointItem, bulletPointItem}), Integer.valueOf(R.drawable.ic_markdown_list_item_biscotto), ComposableSingletons$InfoMediumCardKt.INSTANCE.getLambda$421535147$designSystem_playStoreRelease(), composer, 197040, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InfoMediumCard_noBullets_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1502235782);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoMediumCard_noBullets_preview)155@4830L288:InfoMediumCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1502235782, i, -1, "com.moneyfarm.ds.composables.InfoMediumCard_noBullets_preview (InfoMediumCard.kt:154)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InfoMediumCardKt.INSTANCE.m11588getLambda$1294718206$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoMediumCardKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoMediumCard_noBullets_preview$lambda$14;
                    InfoMediumCard_noBullets_preview$lambda$14 = InfoMediumCardKt.InfoMediumCard_noBullets_preview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoMediumCard_noBullets_preview$lambda$14;
                }
            });
        }
    }
}
