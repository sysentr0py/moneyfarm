package com.moneyfarm.sections.certificates.buy.report;

import android.graphics.Bitmap;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.DocumentReaderKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductReportFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u0084\u0002"}, d2 = {"ReportScreen", "", "productName", "", "isChecked", "", "pdfFile", "Ljava/io/File;", "tempFile", "onClickDownload", "Lkotlin/Function0;", "onChangeCheckbox", "Lkotlin/Function1;", "onClickConfirm", "(Ljava/lang/String;ZLjava/io/File;Ljava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ReportScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "bitmapFile", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductReportFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportScreen$lambda$8(String str, boolean z, File file, File file2, Function0 function0, Function1 function1, Function0 function02, int i, Composer composer, int i2) {
        ReportScreen(str, z, file, file2, function0, function1, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportScreenPreview$lambda$9(int i, Composer composer, int i2) {
        ReportScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReportScreen(final String str, final boolean z, final File file, final File file2, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-890758232);
        ComposerKt.sourceInformation(startRestartGroup, "C(ReportScreen)N(productName,isChecked,pdfFile,tempFile,onClickDownload,onChangeCheckbox,onClickConfirm)141@6819L131,141@6767L183,147@6979L7,149@6992L1935:ProductReportFragment.kt#mok9n7");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(file) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(file2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-890758232, i2, -1, "com.moneyfarm.sections.certificates.buy.report.ReportScreen (ProductReportFragment.kt:140)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1320159957, "CC(remember):ProductReportFragment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(file) | startRestartGroup.changedInstance(file2);
            ProductReportFragmentKt$ReportScreen$bitmapFile$2$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new ProductReportFragmentKt$ReportScreen$bitmapFile$2$1(file, file2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final State produceState = SnapshotStateKt.produceState((Object) null, file, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, ((i2 >> 3) & b.p) | 6);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            int i3 = i2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -296150253, "C157@7211L21,154@7111L1573,190@8693L228:ProductReportFragment.kt#mok9n7");
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -950648921, "C161@7392L10,162@7446L6,159@7258L227,164@7498L10,170@7759L10,171@7816L6,165@7521L334,177@8171L32,179@8312L362,173@7868L806:ProductReportFragment.kt#mok9n7");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13162getCertificateBuyPageExAnteContentTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65530);
            SpacersKt.Spacer12(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13161getCertificateBuyPageExAnteContentSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, str)), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 0, 65530);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13626getDocumentReaderCtaDownloadJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13160getCertificateBuyPageExAnteCheckboxConfirmOperationJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1831753580, "CC(remember):ProductReportFragment.kt#9igjgp");
            boolean z2 = ((i3 & 458752) == 131072) | ((i3 & b.p) == 32);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReportScreen$lambda$7$lambda$6$lambda$3$lambda$2;
                        ReportScreen$lambda$7$lambda$6$lambda$3$lambda$2 = ProductReportFragmentKt.ReportScreen$lambda$7$lambda$6$lambda$3$lambda$2(Function1.this, z);
                        return ReportScreen$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function03 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            DocumentReaderKt.DocumentReader(mo10998smithersCeaDx_A, function0, mo10998smithersCeaDx_A2, function03, null, z ? CheckboxState.Filled : CheckboxState.Empty, ComposableLambdaKt.rememberComposableLambda(1128260021, true, new Function3() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ReportScreen$lambda$7$lambda$6$lambda$5;
                    ReportScreen$lambda$7$lambda$6$lambda$5 = ProductReportFragmentKt.ReportScreen$lambda$7$lambda$6$lambda$5(State.this, str, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ReportScreen$lambda$7$lambda$6$lambda$5;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & b.p) | 1572864, 16);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13164getCertificateBuyPageExAnteCtaNextJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, z, false, function02, startRestartGroup, ((i3 << 15) & 3670016) | 48 | (234881024 & (i3 << 6)), 188);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReportScreen$lambda$8;
                    ReportScreen$lambda$8 = ProductReportFragmentKt.ReportScreen$lambda$8(str, z, file, file2, function0, function1, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ReportScreen$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportScreen$lambda$7$lambda$6$lambda$3$lambda$2(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportScreen$lambda$7$lambda$6$lambda$5(State state, String str, ColumnScope DocumentReader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DocumentReader, "$this$DocumentReader");
        ComposerKt.sourceInformation(composer, "C:ProductReportFragment.kt#mok9n7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1128260021, i, -1, "com.moneyfarm.sections.certificates.buy.report.ReportScreen.<anonymous>.<anonymous>.<anonymous> (ProductReportFragment.kt:180)");
            }
            Bitmap ReportScreen$lambda$1 = ReportScreen$lambda$1(state);
            if (ReportScreen$lambda$1 == null) {
                composer.startReplaceGroup(-419733266);
            } else {
                composer.startReplaceGroup(-419733265);
                ComposerKt.sourceInformation(composer, "*181@8378L264");
                ImageKt.m712Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(ReportScreen$lambda$1), str, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer, 24960, 232);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ReportScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(352363306);
        ComposerKt.sourceInformation(startRestartGroup, "C(ReportScreenPreview)202@9045L361:ProductReportFragment.kt#mok9n7");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(352363306, i, -1, "com.moneyfarm.sections.certificates.buy.report.ReportScreenPreview (ProductReportFragment.kt:201)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ProductReportFragmentKt.INSTANCE.m18416getLambda$270227546$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReportScreenPreview$lambda$9;
                    ReportScreenPreview$lambda$9 = ProductReportFragmentKt.ReportScreenPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ReportScreenPreview$lambda$9;
                }
            });
        }
    }

    private static final Bitmap ReportScreen$lambda$1(State<Bitmap> state) {
        return state.getValue();
    }
}
