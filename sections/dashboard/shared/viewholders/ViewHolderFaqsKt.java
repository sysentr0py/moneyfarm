package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.FAQListKt;
import com.moneyfarm.ds.composables.FaqListStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.FaqsRow;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FaqList;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderFaqs.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"FaqsRow", "", "data", "Lcom/moneyfarm/sections/dashboard/shared/models/FaqsRow;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/dashboard/shared/models/FaqsRow;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FaqListItem", "isFirst", "", "item", "Lcom/moneyfarm/ui/FaqList$Item$Faq;", "(ZLcom/moneyfarm/ui/FaqList$Item$Faq;Landroidx/compose/runtime/Composer;I)V", "ReadMoreItem", "Lcom/moneyfarm/ui/FaqList$Item$ReadMore;", "(ZLcom/moneyfarm/ui/FaqList$Item$ReadMore;Landroidx/compose/runtime/Composer;I)V", "createBottomSheet", "context", "Landroid/content/Context;", "FaqsRowPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderFaqsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqListItem$lambda$6(boolean z, FaqList.Item.Faq faq, int i, Composer composer, int i2) {
        FaqListItem(z, faq, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqsRow$lambda$3(FaqsRow faqsRow, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FaqsRow(faqsRow, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqsRowPreview$lambda$15(int i, Composer composer, int i2) {
        FaqsRowPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReadMoreItem$lambda$9(boolean z, FaqList.Item.ReadMore readMore, int i, Composer composer, int i2) {
        ReadMoreItem(z, readMore, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FaqsRow(final FaqsRow data, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(670718331);
        ComposerKt.sourceInformation(startRestartGroup, "C(FaqsRow)N(data,modifier)55@1966L306,51@1855L417:ViewHolderFaqs.kt#52jspe");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(670718331, i3, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqsRow (ViewHolderFaqs.kt:50)");
            }
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-571303863, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqsRow$lambda$2;
                    FaqsRow$lambda$2 = ViewHolderFaqsKt.FaqsRow$lambda$2(FaqsRow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqsRow$lambda$2;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqsRow$lambda$3;
                    FaqsRow$lambda$3 = ViewHolderFaqsKt.FaqsRow$lambda$3(FaqsRow.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqsRow$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqsRow$lambda$2(FaqsRow faqsRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@1976L290:ViewHolderFaqs.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-571303863, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqsRow.<anonymous> (ViewHolderFaqs.kt:56)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 474437037, "C:ViewHolderFaqs.kt#52jspe");
            composer.startReplaceGroup(1677872809);
            ComposerKt.sourceInformation(composer, "");
            int i2 = 0;
            for (Object obj : faqsRow.getEntries()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                FaqList.Item item = (FaqList.Item) obj;
                if (item instanceof FaqList.Item.Faq) {
                    composer.startReplaceGroup(1728010124);
                    ComposerKt.sourceInformation(composer, "59@2115L29");
                    FaqListItem(i2 == 0, (FaqList.Item.Faq) item, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(item instanceof FaqList.Item.ReadMore)) {
                        composer.startReplaceGroup(1728008455);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1728012653);
                    ComposerKt.sourceInformation(composer, "61@2194L30");
                    ReadMoreItem(i2 == 0, (FaqList.Item.ReadMore) item, composer, 0);
                    composer.endReplaceGroup();
                }
                i2 = i3;
            }
            composer.endReplaceGroup();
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

    public static final void FaqListItem(boolean z, final FaqList.Item.Faq item, Composer composer, final int i) {
        int i2;
        final boolean z2;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(-1094212257);
        ComposerKt.sourceInformation(startRestartGroup, "C(FaqListItem)N(isFirst,item)70@2379L7,74@2480L89,79@2637L11,71@2391L263:ViewHolderFaqs.kt#52jspe");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(item) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            z2 = z;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1094212257, i2, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqListItem (ViewHolderFaqs.kt:69)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            String label = item.getLabel();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 729015160, "CC(remember):ViewHolderFaqs.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context) | ((i2 & b.p) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FaqListItem$lambda$5$lambda$4;
                        FaqListItem$lambda$5$lambda$4 = ViewHolderFaqsKt.FaqListItem$lambda$5$lambda$4(FaqList.Item.Faq.this, context);
                        return FaqListItem$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            z2 = z;
            FAQListKt.FAQListItem(label, z2, (Function0) rememberedValue, null, HugeIcons.INSTANCE.getIcon("help-circle"), FaqListStyle.INSTANCE.alternate(startRestartGroup, 6), startRestartGroup, ((i2 << 3) & b.p) | (HugeIcons.$stable << 12), 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqListItem$lambda$6;
                    FaqListItem$lambda$6 = ViewHolderFaqsKt.FaqListItem$lambda$6(z2, item, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqListItem$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqListItem$lambda$5$lambda$4(FaqList.Item.Faq faq, Context context) {
        Function0<Unit> track = faq.getTrack();
        if (track != null) {
            track.invoke();
        }
        createBottomSheet(context, faq);
        return Unit.INSTANCE;
    }

    private static final void ReadMoreItem(boolean z, final FaqList.Item.ReadMore readMore, Composer composer, final int i) {
        int i2;
        final boolean z2;
        Composer startRestartGroup = composer.startRestartGroup(-1159530073);
        ComposerKt.sourceInformation(startRestartGroup, "C(ReadMoreItem)N(isFirst,item)85@2775L7,89@2876L105,94@3051L11,86@2787L282:ViewHolderFaqs.kt#52jspe");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(readMore) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            z2 = z;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1159530073, i2, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ReadMoreItem (ViewHolderFaqs.kt:84)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            String label = readMore.getLabel();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1911863408, "CC(remember):ViewHolderFaqs.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context) | ((i2 & b.p) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ReadMoreItem$lambda$8$lambda$7;
                        ReadMoreItem$lambda$8$lambda$7 = ViewHolderFaqsKt.ReadMoreItem$lambda$8$lambda$7(FaqList.Item.ReadMore.this, context);
                        return ReadMoreItem$lambda$8$lambda$7;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            z2 = z;
            FAQListKt.FAQListItem(label, z2, (Function0) rememberedValue, null, HugeIcons.INSTANCE.getIcon("arrow-right-01"), FaqListStyle.INSTANCE.alternate(startRestartGroup, 6), startRestartGroup, ((i2 << 3) & b.p) | (HugeIcons.$stable << 12), 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ReadMoreItem$lambda$9;
                    ReadMoreItem$lambda$9 = ViewHolderFaqsKt.ReadMoreItem$lambda$9(z2, readMore, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ReadMoreItem$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReadMoreItem$lambda$8$lambda$7(FaqList.Item.ReadMore readMore, Context context) {
        Function0<Unit> track = readMore.getTrack();
        if (track != null) {
            track.invoke();
        }
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, context, readMore.getUrl(), false, false, false, 0L, 60, null);
        return Unit.INSTANCE;
    }

    private static final void createBottomSheet(Context context, FaqList.Item.Faq faq) {
        FragmentManager supportFragmentManager;
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(faq.getLabel()).setText(faq.getDescription());
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private static final void FaqsRowPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1584442539);
        ComposerKt.sourceInformation(startRestartGroup, "C(FaqsRowPreview)125@4104L61,125@4089L76:ViewHolderFaqs.kt#52jspe");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1584442539, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqsRowPreview (ViewHolderFaqs.kt:116)");
            }
            final FaqsRow faqsRow = new FaqsRow(CollectionsKt.listOf((Object[]) new FaqList.Item[]{new FaqList.Item.Faq("Some Label", "some description", null, 4, null), new FaqList.Item.Faq("Some Label", "some description", null, 4, null), new FaqList.Item.Faq("Some Label", "some description", null, 4, null), new FaqList.Item.ReadMore("Read more", "", null, 4, null)}));
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(305822639, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqsRowPreview$lambda$14;
                    FaqsRowPreview$lambda$14 = ViewHolderFaqsKt.FaqsRowPreview$lambda$14(FaqsRow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqsRowPreview$lambda$14;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqsRowPreview$lambda$15;
                    FaqsRowPreview$lambda$15 = ViewHolderFaqsKt.FaqsRowPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqsRowPreview$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqsRowPreview$lambda$14(final FaqsRow faqsRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@4122L37,126@4114L45:ViewHolderFaqs.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305822639, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqsRowPreview.<anonymous> (ViewHolderFaqs.kt:126)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1092498709, true, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderFaqsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FaqsRowPreview$lambda$14$lambda$13;
                    FaqsRowPreview$lambda$14$lambda$13 = ViewHolderFaqsKt.FaqsRowPreview$lambda$14$lambda$13(FaqsRow.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FaqsRowPreview$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FaqsRowPreview$lambda$14$lambda$13(FaqsRow faqsRow, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@4136L13:ViewHolderFaqs.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1092498709, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.FaqsRowPreview.<anonymous>.<anonymous> (ViewHolderFaqs.kt:127)");
            }
            FaqsRow(faqsRow, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
