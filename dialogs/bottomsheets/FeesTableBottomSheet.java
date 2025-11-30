package com.moneyfarm.dialogs.bottomsheets;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.chip.ChipGroup;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenProductIntroFeesBottomSheetBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoSmallCard;
import com.moneyfarm.ui.Table;
import com.salesforce.marketingcloud.config.a;
import defpackage.SpanEntry;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: FeesTableBottomSheet.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0007)*+,-./Bv\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0010\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010'\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u0019R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet;", "", "context", "Landroid/content/Context;", "headingTitle", "", "headingSubtitle", "title", "subtitle", "tables", "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData;", "tags", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "preselectedTableIndex", "", "customContent", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function2;)V", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "permissionsRequester", "Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "binding", "Lcom/moneyfarm/databinding/ScreenProductIntroFeesBottomSheetBinding;", "bottomSheetCta", "Lcom/moneyfarm/ui/ButtonSimple;", "getBottomSheetCta", "()Lcom/moneyfarm/ui/ButtonSimple;", "download", "select", "table", "show", "Lcom/moneyfarm/dialogs/BottomSheetWrapContentDialog;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "getRootView", "Landroid/view/View;", "BottomSheetData", "TableData", "FeaturesData", "ComparisonData", "LinkData", "InfoSmallCardData", "CustomContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FeesTableBottomSheet {
    public static final int $stable = 8;
    private ActivityResultLauncher<String> activityResultLauncher;
    private final ScreenProductIntroFeesBottomSheetBinding binding;
    private Function0<Unit> download;
    private PermissionsRequester permissionsRequester;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0091 A[LOOP:0: B:10:0x008b->B:12:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FeesTableBottomSheet(Context context, String str, String str2, String str3, String str4, final List<TableData> tables, List<UiModelTag> tags, final int i, final Function2<? super Composer, ? super Integer, Unit> function2) {
        boolean z;
        ComposeView composeView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tables, "tables");
        Intrinsics.checkNotNullParameter(tags, "tags");
        ScreenProductIntroFeesBottomSheetBinding inflate = ScreenProductIntroFeesBottomSheetBinding.inflate(LayoutInflater.from(context));
        TextView feesBottomSheetHeadingTitle = inflate.feesBottomSheetHeadingTitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetHeadingTitle, "feesBottomSheetHeadingTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetHeadingTitle, str);
        TextView feesBottomSheetHeadingSubtitle = inflate.feesBottomSheetHeadingSubtitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetHeadingSubtitle, "feesBottomSheetHeadingSubtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetHeadingSubtitle, str2);
        LinearLayout feesBottomSheetHeading = inflate.feesBottomSheetHeading;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetHeading, "feesBottomSheetHeading");
        LinearLayout linearLayout = feesBottomSheetHeading;
        TextView feesBottomSheetHeadingTitle2 = inflate.feesBottomSheetHeadingTitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetHeadingTitle2, "feesBottomSheetHeadingTitle");
        boolean z2 = true;
        if (feesBottomSheetHeadingTitle2.getVisibility() != 0) {
            TextView feesBottomSheetHeadingSubtitle2 = inflate.feesBottomSheetHeadingSubtitle;
            Intrinsics.checkNotNullExpressionValue(feesBottomSheetHeadingSubtitle2, "feesBottomSheetHeadingSubtitle");
            if (feesBottomSheetHeadingSubtitle2.getVisibility() != 0) {
                z = false;
                linearLayout.setVisibility(!z ? 0 : 8);
                TextView feesBottomSheetTitle = inflate.feesBottomSheetTitle;
                Intrinsics.checkNotNullExpressionValue(feesBottomSheetTitle, "feesBottomSheetTitle");
                DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetTitle, str3);
                TextView feesBottomSheetSubtitle = inflate.feesBottomSheetSubtitle;
                Intrinsics.checkNotNullExpressionValue(feesBottomSheetSubtitle, "feesBottomSheetSubtitle");
                DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetSubtitle, str4);
                ChipGroup chipGroup = inflate.feesBottomSheetTags;
                chipGroup.removeAllViews();
                for (UiModelTag uiModelTag : tags) {
                    Intrinsics.checkNotNull(chipGroup);
                    DashboardViewHolderExtensionsKt.addTag(chipGroup, uiModelTag);
                }
                Intrinsics.checkNotNull(chipGroup);
                chipGroup.setVisibility(tags.isEmpty() ? 0 : 8);
                ComposeView composeView2 = inflate.feesBottomSheetTabsHolder;
                Intrinsics.checkNotNull(composeView2);
                composeView = composeView2;
                composeView.setVisibility(!(tables.size() <= 1) ? 0 : 8);
                if (composeView.getVisibility() == 0) {
                    composeView2.setContent(ComposableLambdaKt.composableLambdaInstance(1359799977, true, new Function2() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit binding$lambda$12$lambda$7$lambda$6;
                            binding$lambda$12$lambda$7$lambda$6 = FeesTableBottomSheet.binding$lambda$12$lambda$7$lambda$6(tables, i, this, (Composer) obj, ((Integer) obj2).intValue());
                            return binding$lambda$12$lambda$7$lambda$6;
                        }
                    }));
                }
                ComposeView composeView3 = inflate.feesBottomSheetCustomContent;
                Intrinsics.checkNotNull(composeView3);
                ComposeView composeView4 = composeView3;
                if (function2 == null) {
                    composeView3.setContent(ComposableLambdaKt.composableLambdaInstance(-1501161933, true, new Function2() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit binding$lambda$12$lambda$11$lambda$10$lambda$9;
                            binding$lambda$12$lambda$11$lambda$10$lambda$9 = FeesTableBottomSheet.binding$lambda$12$lambda$11$lambda$10$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                            return binding$lambda$12$lambda$11$lambda$10$lambda$9;
                        }
                    }));
                } else {
                    z2 = false;
                }
                composeView4.setVisibility(z2 ? 0 : 8);
                Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
                this.binding = inflate;
                select(tables.get(i));
                this.download = new Function0() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
            }
        }
        z = true;
        linearLayout.setVisibility(!z ? 0 : 8);
        TextView feesBottomSheetTitle2 = inflate.feesBottomSheetTitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetTitle2, "feesBottomSheetTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetTitle2, str3);
        TextView feesBottomSheetSubtitle2 = inflate.feesBottomSheetSubtitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetSubtitle2, "feesBottomSheetSubtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetSubtitle2, str4);
        ChipGroup chipGroup2 = inflate.feesBottomSheetTags;
        chipGroup2.removeAllViews();
        while (r6.hasNext()) {
        }
        Intrinsics.checkNotNull(chipGroup2);
        chipGroup2.setVisibility(tags.isEmpty() ? 0 : 8);
        ComposeView composeView22 = inflate.feesBottomSheetTabsHolder;
        Intrinsics.checkNotNull(composeView22);
        composeView = composeView22;
        composeView.setVisibility(!(tables.size() <= 1) ? 0 : 8);
        if (composeView.getVisibility() == 0) {
        }
        ComposeView composeView32 = inflate.feesBottomSheetCustomContent;
        Intrinsics.checkNotNull(composeView32);
        ComposeView composeView42 = composeView32;
        if (function2 == null) {
        }
        composeView42.setVisibility(z2 ? 0 : 8);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        this.binding = inflate;
        select(tables.get(i));
        this.download = new Function0() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
    }

    public /* synthetic */ FeesTableBottomSheet(Context context, String str, String str2, String str3, String str4, List list, List list2, int i, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, str3, str4, list, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? null : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit binding$lambda$12$lambda$7$lambda$6(final List list, final int i, final FeesTableBottomSheet feesTableBottomSheet, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C73@2881L368,73@2866L383:FeesTableBottomSheet.kt#erq7yf");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1359799977, i2, -1, "com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.binding.<anonymous>.<anonymous>.<anonymous> (FeesTableBottomSheet.kt:73)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-364886355, true, new Function2() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit binding$lambda$12$lambda$7$lambda$6$lambda$5;
                    binding$lambda$12$lambda$7$lambda$6$lambda$5 = FeesTableBottomSheet.binding$lambda$12$lambda$7$lambda$6$lambda$5(list, i, feesTableBottomSheet, (Composer) obj, ((Integer) obj2).intValue());
                    return binding$lambda$12$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit binding$lambda$12$lambda$7$lambda$6$lambda$5(final List list, int i, final FeesTableBottomSheet feesTableBottomSheet, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C78@3153L74,74@2907L320:FeesTableBottomSheet.kt#erq7yf");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-364886355, i2, -1, "com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.binding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeesTableBottomSheet.kt:74)");
            }
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TableData) it.next()).getTableSelectorLabel());
            }
            ArrayList arrayList2 = arrayList;
            ComposerKt.sourceInformationMarkerStart(composer, 1531539895, "CC(remember):FeesTableBottomSheet.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(feesTableBottomSheet) | composer.changedInstance(list);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit binding$lambda$12$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        binding$lambda$12$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = FeesTableBottomSheet.binding$lambda$12$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(FeesTableBottomSheet.this, list, ((Integer) obj).intValue());
                        return binding$lambda$12$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(secondary, arrayList2, null, i, (Function1) rememberedValue, composer, Variant.Secondary.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit binding$lambda$12$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(FeesTableBottomSheet feesTableBottomSheet, List list, int i) {
        feesTableBottomSheet.select((TableData) list.get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit binding$lambda$12$lambda$11$lambda$10$lambda$9(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3447L63,89@3432L78:FeesTableBottomSheet.kt#erq7yf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1501161933, i, -1, "com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.binding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeesTableBottomSheet.kt:89)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1464969903, true, new Function2() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit binding$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    binding$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = FeesTableBottomSheet.binding$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return binding$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit binding$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3473L15:FeesTableBottomSheet.kt#erq7yf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1464969903, i, -1, "com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet.binding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeesTableBottomSheet.kt:90)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final ButtonSimple getBottomSheetCta() {
        ButtonSimple feesBottomSheetCta = this.binding.feesBottomSheetCta;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetCta, "feesBottomSheetCta");
        return feesBottomSheetCta;
    }

    private final void select(TableData table) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        CharSequence charSequence;
        ScreenProductIntroFeesBottomSheetBinding screenProductIntroFeesBottomSheetBinding = this.binding;
        TextView feesBottomSheetFooter = screenProductIntroFeesBottomSheetBinding.feesBottomSheetFooter;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetFooter, "feesBottomSheetFooter");
        DSExtensionsKt.setTextAndHideIfEmpty(feesBottomSheetFooter, table.getFooter());
        InfoSmallCard infoSmallCard = screenProductIntroFeesBottomSheetBinding.feesBottomSheetMgm;
        Intrinsics.checkNotNull(infoSmallCard);
        InfoSmallCard infoSmallCard2 = infoSmallCard;
        InfoSmallCardData memberGetMember = table.getMemberGetMember();
        if (memberGetMember != null) {
            infoSmallCard.setStyle(memberGetMember.getStyle());
            infoSmallCard.setTitle(memberGetMember.getTitle());
            infoSmallCard.setText(memberGetMember.getText());
            Integer illustrationRes = memberGetMember.getIllustrationRes();
            infoSmallCard.setIllustration(illustrationRes != null ? illustrationRes.intValue() : 0);
            z = true;
        } else {
            z = false;
        }
        infoSmallCard2.setVisibility(z ? 0 : 8);
        Table table2 = screenProductIntroFeesBottomSheetBinding.feesBottomSheetTable;
        List<TableData.SectionData> sections = table.getSections();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, 10));
        for (TableData.SectionData sectionData : sections) {
            String title = sectionData.getTitle();
            List<TableData.SectionData.EntryData> entries = sectionData.getEntries();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            for (TableData.SectionData.EntryData entryData : entries) {
                String label = entryData.getLabel();
                String discountedValue = entryData.getDiscountedValue();
                if (discountedValue != null) {
                    Context context = screenProductIntroFeesBottomSheetBinding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    charSequence = isNotAttached.setSpanEntries(context, entryData.getValue() + StringUtils.SPACE + discountedValue, new SpanEntry(entryData.getValue(), Integer.valueOf(R.color.TextLabelLighter), false, false, true, 12, null), new SpanEntry(discountedValue, null, false, false, false, 30, null));
                    if (charSequence != null) {
                        arrayList2.add(new Table.SectionModel.LabelValue(label, charSequence, null, null, 12, null));
                    }
                }
                charSequence = entryData.getValue();
                arrayList2.add(new Table.SectionModel.LabelValue(label, charSequence, null, null, 12, null));
            }
            arrayList.add(new Table.SectionModel(title, 0, arrayList2, 2, null));
        }
        table2.setup(arrayList);
        List<LinkData> links = table.getLinks();
        FeaturesData featuresData = null;
        if (links.isEmpty()) {
            links = null;
        }
        if (links != null) {
            LinearLayout linearLayout = screenProductIntroFeesBottomSheetBinding.feesBottomSheetLinks;
            linearLayout.removeAllViews();
            for (final LinkData linkData : links) {
                Context context2 = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                final LinkSimple linkSimple = new LinkSimple(context2);
                linkSimple.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                linkSimple.setText(linkData.getLabel());
                LinkSimple.setIcon$default(linkSimple, null, linkData.getIcon(), 20, 0, 9, null);
                linkSimple.setStyle(LinkStyle.Normal);
                linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FeesTableBottomSheet.select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(FeesTableBottomSheet.this, linkSimple, linkData, view);
                    }
                });
                linearLayout.addView(linkSimple);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        LinearLayout feesBottomSheetLinks = screenProductIntroFeesBottomSheetBinding.feesBottomSheetLinks;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetLinks, "feesBottomSheetLinks");
        feesBottomSheetLinks.setVisibility(z2 ? 0 : 8);
        FeaturesData features = table.getFeatures();
        List<FeatureList.Item> features2 = features != null ? features.getFeatures() : null;
        if (features2 != null && !features2.isEmpty()) {
            featuresData = features;
        }
        if (featuresData != null) {
            screenProductIntroFeesBottomSheetBinding.feesBottomSheetFeaturesTitle.setText(featuresData.getLabel());
            screenProductIntroFeesBottomSheetBinding.feesBottomSheetFeatures.setItems(featuresData.getFeatures());
            z3 = true;
        } else {
            z3 = false;
        }
        TextView feesBottomSheetFeaturesTitle = screenProductIntroFeesBottomSheetBinding.feesBottomSheetFeaturesTitle;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetFeaturesTitle, "feesBottomSheetFeaturesTitle");
        feesBottomSheetFeaturesTitle.setVisibility(z3 ? 0 : 8);
        FeatureList feesBottomSheetFeatures = screenProductIntroFeesBottomSheetBinding.feesBottomSheetFeatures;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetFeatures, "feesBottomSheetFeatures");
        feesBottomSheetFeatures.setVisibility(z3 ? 0 : 8);
        ComparisonData comparison = table.getComparison();
        if (comparison != null) {
            screenProductIntroFeesBottomSheetBinding.feesBottomSheetComparisonTitle.setText(comparison.getTitle());
            screenProductIntroFeesBottomSheetBinding.feesBottomSheetComparisonSubtitle.setText(comparison.getSubtitle());
            MarkdownView.setText$default(screenProductIntroFeesBottomSheetBinding.feesBottomSheetComparisonMarkdown, comparison.getMarkdown(), null, null, 6, null);
            z4 = true;
        } else {
            z4 = false;
        }
        LinearLayout feesBottomSheetComparison = screenProductIntroFeesBottomSheetBinding.feesBottomSheetComparison;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetComparison, "feesBottomSheetComparison");
        feesBottomSheetComparison.setVisibility(z4 ? 0 : 8);
        LinearLayout feesBottomSheetComparison2 = screenProductIntroFeesBottomSheetBinding.feesBottomSheetComparison;
        Intrinsics.checkNotNullExpressionValue(feesBottomSheetComparison2, "feesBottomSheetComparison");
        feesBottomSheetComparison2.setVisibility(z4 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(FeesTableBottomSheet feesTableBottomSheet, final LinkSimple linkSimple, final LinkData linkData, View view) {
        feesTableBottomSheet.download = new Function0() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$20;
                select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$20 = FeesTableBottomSheet.select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$20(LinkSimple.this, linkData);
                return select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$20;
            }
        };
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!companion.canWriteExternalStorage(context)) {
            Context context2 = linkSimple.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context2);
            if (parentFragmentActivity != null) {
                ActivityResultLauncher<String> activityResultLauncher = feesTableBottomSheet.activityResultLauncher;
                if (activityResultLauncher != null) {
                    PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(parentFragmentActivity, activityResultLauncher);
                }
                PermissionsRequester permissionsRequester = feesTableBottomSheet.permissionsRequester;
                if (permissionsRequester != null) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(parentFragmentActivity), null, null, new FeesTableBottomSheet$select$1$4$1$1$1$1$2$2$1(permissionsRequester, null), 3, null);
                    return;
                }
                return;
            }
            return;
        }
        feesTableBottomSheet.download.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit select$lambda$35$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$20(LinkSimple linkSimple, LinkData linkData) {
        CommonUtils.INSTANCE.download(linkSimple.getContext(), "https://api.moneyfarm.com/" + linkData.getPath(), linkData.getFileName());
        return Unit.INSTANCE;
    }

    public final BottomSheetWrapContentDialog show(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        this.activityResultLauncher = bottomSheetWrapContentDialog.registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FeesTableBottomSheet.show$lambda$37$lambda$36(FeesTableBottomSheet.this, (Boolean) obj);
            }
        });
        NestedScrollView root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return bottomSheetWrapContentDialog.show(fragment, root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$37$lambda$36(FeesTableBottomSheet feesTableBottomSheet, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            feesTableBottomSheet.download.invoke();
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context context = feesTableBottomSheet.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.showRationaleForWriteExternalStorage(context);
    }

    public final BottomSheetWrapContentDialog show(Context context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return null;
        }
        BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        this.activityResultLauncher = bottomSheetWrapContentDialog.registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FeesTableBottomSheet.show$lambda$40$lambda$39$lambda$38(FeesTableBottomSheet.this, (Boolean) obj);
            }
        });
        NestedScrollView root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return bottomSheetWrapContentDialog.show(supportFragmentManager, root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$40$lambda$39$lambda$38(FeesTableBottomSheet feesTableBottomSheet, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            feesTableBottomSheet.download.invoke();
            return;
        }
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context context = feesTableBottomSheet.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.showRationaleForWriteExternalStorage(context);
    }

    public final View getRootView(PermissionsRequester permissionsRequester) {
        Intrinsics.checkNotNullParameter(permissionsRequester, "permissionsRequester");
        this.permissionsRequester = permissionsRequester;
        NestedScrollView root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jo\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006+"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "", "headingTitle", "", "headingSubtitle", "title", "subtitle", "tables", "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData;", "tags", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "customContent", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent;Ljava/lang/String;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingSubtitle", "getTitle", "getSubtitle", "getTables", "()Ljava/util/List;", "getTags", "getCustomContent", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent;", "getCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class BottomSheetData {
        public static final int $stable = 8;
        private final String cta;
        private final CustomContent customContent;
        private final String headingSubtitle;
        private final String headingTitle;
        private final String subtitle;
        private final List<TableData> tables;
        private final List<UiModelTag> tags;
        private final String title;

        public static /* synthetic */ BottomSheetData copy$default(BottomSheetData bottomSheetData, String str, String str2, String str3, String str4, List list, List list2, CustomContent customContent, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bottomSheetData.headingTitle;
            }
            if ((i & 2) != 0) {
                str2 = bottomSheetData.headingSubtitle;
            }
            if ((i & 4) != 0) {
                str3 = bottomSheetData.title;
            }
            if ((i & 8) != 0) {
                str4 = bottomSheetData.subtitle;
            }
            if ((i & 16) != 0) {
                list = bottomSheetData.tables;
            }
            if ((i & 32) != 0) {
                list2 = bottomSheetData.tags;
            }
            if ((i & 64) != 0) {
                customContent = bottomSheetData.customContent;
            }
            if ((i & 128) != 0) {
                str5 = bottomSheetData.cta;
            }
            CustomContent customContent2 = customContent;
            String str6 = str5;
            List list3 = list;
            List list4 = list2;
            return bottomSheetData.copy(str, str2, str3, str4, list3, list4, customContent2, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeadingTitle() {
            return this.headingTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHeadingSubtitle() {
            return this.headingSubtitle;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<TableData> component5() {
            return this.tables;
        }

        public final List<UiModelTag> component6() {
            return this.tags;
        }

        /* renamed from: component7, reason: from getter */
        public final CustomContent getCustomContent() {
            return this.customContent;
        }

        /* renamed from: component8, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        public final BottomSheetData copy(String headingTitle, String headingSubtitle, String title, String subtitle, List<TableData> tables, List<UiModelTag> tags, CustomContent customContent, String cta) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new BottomSheetData(headingTitle, headingSubtitle, title, subtitle, tables, tags, customContent, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheetData)) {
                return false;
            }
            BottomSheetData bottomSheetData = (BottomSheetData) other;
            return Intrinsics.areEqual(this.headingTitle, bottomSheetData.headingTitle) && Intrinsics.areEqual(this.headingSubtitle, bottomSheetData.headingSubtitle) && Intrinsics.areEqual(this.title, bottomSheetData.title) && Intrinsics.areEqual(this.subtitle, bottomSheetData.subtitle) && Intrinsics.areEqual(this.tables, bottomSheetData.tables) && Intrinsics.areEqual(this.tags, bottomSheetData.tags) && Intrinsics.areEqual(this.customContent, bottomSheetData.customContent) && Intrinsics.areEqual(this.cta, bottomSheetData.cta);
        }

        public int hashCode() {
            String str = this.headingTitle;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headingSubtitle;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitle;
            int hashCode4 = (((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.tables.hashCode()) * 31) + this.tags.hashCode()) * 31;
            CustomContent customContent = this.customContent;
            return ((hashCode4 + (customContent != null ? customContent.hashCode() : 0)) * 31) + this.cta.hashCode();
        }

        public String toString() {
            return "BottomSheetData(headingTitle=" + this.headingTitle + ", headingSubtitle=" + this.headingSubtitle + ", title=" + this.title + ", subtitle=" + this.subtitle + ", tables=" + this.tables + ", tags=" + this.tags + ", customContent=" + this.customContent + ", cta=" + this.cta + ")";
        }

        public BottomSheetData(String str, String str2, String str3, String str4, List<TableData> tables, List<UiModelTag> tags, CustomContent customContent, String cta) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.headingTitle = str;
            this.headingSubtitle = str2;
            this.title = str3;
            this.subtitle = str4;
            this.tables = tables;
            this.tags = tags;
            this.customContent = customContent;
            this.cta = cta;
        }

        public final String getHeadingTitle() {
            return this.headingTitle;
        }

        public final String getHeadingSubtitle() {
            return this.headingSubtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<TableData> getTables() {
            return this.tables;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ BottomSheetData(String str, String str2, String str3, String str4, List list, List list2, CustomContent customContent, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, list, list2, r9, r10);
            String str6;
            CustomContent customContent2;
            str = (i & 1) != 0 ? null : str;
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            str4 = (i & 8) != 0 ? null : str4;
            list2 = (i & 32) != 0 ? CollectionsKt.emptyList() : list2;
            if ((i & 64) != 0) {
                str6 = str5;
                customContent2 = null;
            } else {
                str6 = str5;
                customContent2 = customContent;
            }
        }

        public final List<UiModelTag> getTags() {
            return this.tags;
        }

        public final CustomContent getCustomContent() {
            return this.customContent;
        }

        public final String getCta() {
            return this.cta;
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001,B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData;", "", "tableSelectorLabel", "", "sections", "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData;", "footer", "links", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$LinkData;", "features", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$FeaturesData;", "comparison", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$ComparisonData;", "memberGetMember", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$InfoSmallCardData;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$FeaturesData;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$ComparisonData;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$InfoSmallCardData;)V", "getTableSelectorLabel", "()Ljava/lang/String;", "getSections", "()Ljava/util/List;", "getFooter", "getLinks", "getFeatures", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$FeaturesData;", "getComparison", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$ComparisonData;", "getMemberGetMember", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$InfoSmallCardData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "SectionData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class TableData {
        public static final int $stable = 8;
        private final ComparisonData comparison;
        private final FeaturesData features;
        private final String footer;
        private final List<LinkData> links;
        private final InfoSmallCardData memberGetMember;
        private final List<SectionData> sections;
        private final String tableSelectorLabel;

        public static /* synthetic */ TableData copy$default(TableData tableData, String str, List list, String str2, List list2, FeaturesData featuresData, ComparisonData comparisonData, InfoSmallCardData infoSmallCardData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tableData.tableSelectorLabel;
            }
            if ((i & 2) != 0) {
                list = tableData.sections;
            }
            if ((i & 4) != 0) {
                str2 = tableData.footer;
            }
            if ((i & 8) != 0) {
                list2 = tableData.links;
            }
            if ((i & 16) != 0) {
                featuresData = tableData.features;
            }
            if ((i & 32) != 0) {
                comparisonData = tableData.comparison;
            }
            if ((i & 64) != 0) {
                infoSmallCardData = tableData.memberGetMember;
            }
            ComparisonData comparisonData2 = comparisonData;
            InfoSmallCardData infoSmallCardData2 = infoSmallCardData;
            FeaturesData featuresData2 = featuresData;
            String str3 = str2;
            return tableData.copy(str, list, str3, list2, featuresData2, comparisonData2, infoSmallCardData2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTableSelectorLabel() {
            return this.tableSelectorLabel;
        }

        public final List<SectionData> component2() {
            return this.sections;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        public final List<LinkData> component4() {
            return this.links;
        }

        /* renamed from: component5, reason: from getter */
        public final FeaturesData getFeatures() {
            return this.features;
        }

        /* renamed from: component6, reason: from getter */
        public final ComparisonData getComparison() {
            return this.comparison;
        }

        /* renamed from: component7, reason: from getter */
        public final InfoSmallCardData getMemberGetMember() {
            return this.memberGetMember;
        }

        public final TableData copy(String tableSelectorLabel, List<SectionData> sections, String footer, List<LinkData> links, FeaturesData features, ComparisonData comparison, InfoSmallCardData memberGetMember) {
            Intrinsics.checkNotNullParameter(tableSelectorLabel, "tableSelectorLabel");
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(links, "links");
            return new TableData(tableSelectorLabel, sections, footer, links, features, comparison, memberGetMember);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableData)) {
                return false;
            }
            TableData tableData = (TableData) other;
            return Intrinsics.areEqual(this.tableSelectorLabel, tableData.tableSelectorLabel) && Intrinsics.areEqual(this.sections, tableData.sections) && Intrinsics.areEqual(this.footer, tableData.footer) && Intrinsics.areEqual(this.links, tableData.links) && Intrinsics.areEqual(this.features, tableData.features) && Intrinsics.areEqual(this.comparison, tableData.comparison) && Intrinsics.areEqual(this.memberGetMember, tableData.memberGetMember);
        }

        public int hashCode() {
            int hashCode = ((this.tableSelectorLabel.hashCode() * 31) + this.sections.hashCode()) * 31;
            String str = this.footer;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.links.hashCode()) * 31;
            FeaturesData featuresData = this.features;
            int hashCode3 = (hashCode2 + (featuresData == null ? 0 : featuresData.hashCode())) * 31;
            ComparisonData comparisonData = this.comparison;
            int hashCode4 = (hashCode3 + (comparisonData == null ? 0 : comparisonData.hashCode())) * 31;
            InfoSmallCardData infoSmallCardData = this.memberGetMember;
            return hashCode4 + (infoSmallCardData != null ? infoSmallCardData.hashCode() : 0);
        }

        public String toString() {
            return "TableData(tableSelectorLabel=" + this.tableSelectorLabel + ", sections=" + this.sections + ", footer=" + this.footer + ", links=" + this.links + ", features=" + this.features + ", comparison=" + this.comparison + ", memberGetMember=" + this.memberGetMember + ")";
        }

        public TableData(String tableSelectorLabel, List<SectionData> sections, String str, List<LinkData> links, FeaturesData featuresData, ComparisonData comparisonData, InfoSmallCardData infoSmallCardData) {
            Intrinsics.checkNotNullParameter(tableSelectorLabel, "tableSelectorLabel");
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(links, "links");
            this.tableSelectorLabel = tableSelectorLabel;
            this.sections = sections;
            this.footer = str;
            this.links = links;
            this.features = featuresData;
            this.comparison = comparisonData;
            this.memberGetMember = infoSmallCardData;
        }

        public final String getTableSelectorLabel() {
            return this.tableSelectorLabel;
        }

        public final List<SectionData> getSections() {
            return this.sections;
        }

        public final String getFooter() {
            return this.footer;
        }

        public /* synthetic */ TableData(String str, List list, String str2, List list2, FeaturesData featuresData, ComparisonData comparisonData, InfoSmallCardData infoSmallCardData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? null : featuresData, (i & 32) != 0 ? null : comparisonData, (i & 64) != 0 ? null : infoSmallCardData);
        }

        public final List<LinkData> getLinks() {
            return this.links;
        }

        public final FeaturesData getFeatures() {
            return this.features;
        }

        public final ComparisonData getComparison() {
            return this.comparison;
        }

        public final InfoSmallCardData getMemberGetMember() {
            return this.memberGetMember;
        }

        /* compiled from: FeesTableBottomSheet.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData;", "", "title", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData$EntryData;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "EntryData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class SectionData {
            public static final int $stable = 8;
            private final List<EntryData> entries;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SectionData copy$default(SectionData sectionData, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sectionData.title;
                }
                if ((i & 2) != 0) {
                    list = sectionData.entries;
                }
                return sectionData.copy(str, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final List<EntryData> component2() {
                return this.entries;
            }

            public final SectionData copy(String title, List<EntryData> entries) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(entries, "entries");
                return new SectionData(title, entries);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SectionData)) {
                    return false;
                }
                SectionData sectionData = (SectionData) other;
                return Intrinsics.areEqual(this.title, sectionData.title) && Intrinsics.areEqual(this.entries, sectionData.entries);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.entries.hashCode();
            }

            public String toString() {
                return "SectionData(title=" + this.title + ", entries=" + this.entries + ")";
            }

            /* compiled from: FeesTableBottomSheet.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData$EntryData;", "", "label", "", "value", "discountedValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getDiscountedValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class EntryData {
                public static final int $stable = 0;
                private final String discountedValue;
                private final String label;
                private final String value;

                public static /* synthetic */ EntryData copy$default(EntryData entryData, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = entryData.label;
                    }
                    if ((i & 2) != 0) {
                        str2 = entryData.value;
                    }
                    if ((i & 4) != 0) {
                        str3 = entryData.discountedValue;
                    }
                    return entryData.copy(str, str2, str3);
                }

                /* renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* renamed from: component2, reason: from getter */
                public final String getValue() {
                    return this.value;
                }

                /* renamed from: component3, reason: from getter */
                public final String getDiscountedValue() {
                    return this.discountedValue;
                }

                public final EntryData copy(String label, String value, String discountedValue) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(value, "value");
                    return new EntryData(label, value, discountedValue);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof EntryData)) {
                        return false;
                    }
                    EntryData entryData = (EntryData) other;
                    return Intrinsics.areEqual(this.label, entryData.label) && Intrinsics.areEqual(this.value, entryData.value) && Intrinsics.areEqual(this.discountedValue, entryData.discountedValue);
                }

                public int hashCode() {
                    int hashCode = ((this.label.hashCode() * 31) + this.value.hashCode()) * 31;
                    String str = this.discountedValue;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "EntryData(label=" + this.label + ", value=" + this.value + ", discountedValue=" + this.discountedValue + ")";
                }

                public EntryData(String label, String value, String str) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.label = label;
                    this.value = value;
                    this.discountedValue = str;
                }

                public /* synthetic */ EntryData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : str3);
                }

                public final String getDiscountedValue() {
                    return this.discountedValue;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            public SectionData(String title, List<EntryData> entries) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(entries, "entries");
                this.title = title;
                this.entries = entries;
            }

            public final List<EntryData> getEntries() {
                return this.entries;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$FeaturesData;", "", "label", "", "features", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class FeaturesData {
        public static final int $stable = 8;
        private final List<FeatureList.Item> features;
        private final String label;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeaturesData copy$default(FeaturesData featuresData, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = featuresData.label;
            }
            if ((i & 2) != 0) {
                list = featuresData.features;
            }
            return featuresData.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final List<FeatureList.Item> component2() {
            return this.features;
        }

        public final FeaturesData copy(String label, List<FeatureList.Item> features) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(features, "features");
            return new FeaturesData(label, features);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeaturesData)) {
                return false;
            }
            FeaturesData featuresData = (FeaturesData) other;
            return Intrinsics.areEqual(this.label, featuresData.label) && Intrinsics.areEqual(this.features, featuresData.features);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.features.hashCode();
        }

        public String toString() {
            return "FeaturesData(label=" + this.label + ", features=" + this.features + ")";
        }

        public FeaturesData(String label, List<FeatureList.Item> features) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(features, "features");
            this.label = label;
            this.features = features;
        }

        public final List<FeatureList.Item> getFeatures() {
            return this.features;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$ComparisonData;", "", "title", "", "subtitle", "markdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getMarkdown", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ComparisonData {
        public static final int $stable = 0;
        private final String markdown;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ ComparisonData copy$default(ComparisonData comparisonData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = comparisonData.title;
            }
            if ((i & 2) != 0) {
                str2 = comparisonData.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = comparisonData.markdown;
            }
            return comparisonData.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component3, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        public final ComparisonData copy(String title, String subtitle, String markdown) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            return new ComparisonData(title, subtitle, markdown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComparisonData)) {
                return false;
            }
            ComparisonData comparisonData = (ComparisonData) other;
            return Intrinsics.areEqual(this.title, comparisonData.title) && Intrinsics.areEqual(this.subtitle, comparisonData.subtitle) && Intrinsics.areEqual(this.markdown, comparisonData.markdown);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.markdown.hashCode();
        }

        public String toString() {
            return "ComparisonData(title=" + this.title + ", subtitle=" + this.subtitle + ", markdown=" + this.markdown + ")";
        }

        public ComparisonData(String title, String subtitle, String markdown) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            this.title = title;
            this.subtitle = subtitle;
            this.markdown = markdown;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$LinkData;", "", "label", "", a.j, "fileName", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;)V", "getLabel", "()Ljava/lang/String;", "getPath", "getFileName", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class LinkData {
        public static final int $stable = 8;
        private final String fileName;
        private final IconInterface icon;
        private final String label;
        private final String path;

        public static /* synthetic */ LinkData copy$default(LinkData linkData, String str, String str2, String str3, IconInterface iconInterface, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkData.label;
            }
            if ((i & 2) != 0) {
                str2 = linkData.path;
            }
            if ((i & 4) != 0) {
                str3 = linkData.fileName;
            }
            if ((i & 8) != 0) {
                iconInterface = linkData.icon;
            }
            return linkData.copy(str, str2, str3, iconInterface);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* renamed from: component4, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        public final LinkData copy(String label, String path, String fileName, IconInterface icon) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new LinkData(label, path, fileName, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkData)) {
                return false;
            }
            LinkData linkData = (LinkData) other;
            return Intrinsics.areEqual(this.label, linkData.label) && Intrinsics.areEqual(this.path, linkData.path) && Intrinsics.areEqual(this.fileName, linkData.fileName) && Intrinsics.areEqual(this.icon, linkData.icon);
        }

        public int hashCode() {
            int hashCode = ((((this.label.hashCode() * 31) + this.path.hashCode()) * 31) + this.fileName.hashCode()) * 31;
            IconInterface iconInterface = this.icon;
            return hashCode + (iconInterface == null ? 0 : iconInterface.hashCode());
        }

        public String toString() {
            return "LinkData(label=" + this.label + ", path=" + this.path + ", fileName=" + this.fileName + ", icon=" + this.icon + ")";
        }

        public LinkData(String label, String path, String fileName, IconInterface iconInterface) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.label = label;
            this.path = path;
            this.fileName = fileName;
            this.icon = iconInterface;
        }

        public /* synthetic */ LinkData(String str, String str2, String str3, IconInterface iconInterface, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? null : iconInterface);
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$InfoSmallCardData;", "", "style", "Lcom/moneyfarm/ui/InfoSmallCard$Style;", "title", "", "text", "illustrationRes", "", "<init>", "(Lcom/moneyfarm/ui/InfoSmallCard$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getStyle", "()Lcom/moneyfarm/ui/InfoSmallCard$Style;", "getTitle", "()Ljava/lang/String;", "getText", "getIllustrationRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Lcom/moneyfarm/ui/InfoSmallCard$Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$InfoSmallCardData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InfoSmallCardData {
        public static final int $stable = 0;
        private final Integer illustrationRes;
        private final InfoSmallCard.Style style;
        private final String text;
        private final String title;

        public static /* synthetic */ InfoSmallCardData copy$default(InfoSmallCardData infoSmallCardData, InfoSmallCard.Style style, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                style = infoSmallCardData.style;
            }
            if ((i & 2) != 0) {
                str = infoSmallCardData.title;
            }
            if ((i & 4) != 0) {
                str2 = infoSmallCardData.text;
            }
            if ((i & 8) != 0) {
                num = infoSmallCardData.illustrationRes;
            }
            return infoSmallCardData.copy(style, str, str2, num);
        }

        /* renamed from: component1, reason: from getter */
        public final InfoSmallCard.Style getStyle() {
            return this.style;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getIllustrationRes() {
            return this.illustrationRes;
        }

        public final InfoSmallCardData copy(InfoSmallCard.Style style, String title, String text, Integer illustrationRes) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new InfoSmallCardData(style, title, text, illustrationRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoSmallCardData)) {
                return false;
            }
            InfoSmallCardData infoSmallCardData = (InfoSmallCardData) other;
            return this.style == infoSmallCardData.style && Intrinsics.areEqual(this.title, infoSmallCardData.title) && Intrinsics.areEqual(this.text, infoSmallCardData.text) && Intrinsics.areEqual(this.illustrationRes, infoSmallCardData.illustrationRes);
        }

        public int hashCode() {
            int hashCode = ((((this.style.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31;
            Integer num = this.illustrationRes;
            return hashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "InfoSmallCardData(style=" + this.style + ", title=" + this.title + ", text=" + this.text + ", illustrationRes=" + this.illustrationRes + ")";
        }

        public InfoSmallCardData(InfoSmallCard.Style style, String title, String text, Integer num) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.style = style;
            this.title = title;
            this.text = text;
            this.illustrationRes = num;
        }

        public /* synthetic */ InfoSmallCardData(InfoSmallCard.Style style, String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, str, str2, (i & 8) != 0 ? null : num);
        }

        public final Integer getIllustrationRes() {
            return this.illustrationRes;
        }

        public final InfoSmallCard.Style getStyle() {
            return this.style;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: FeesTableBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent;", "", "CustodyFeeData", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent$CustodyFeeData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface CustomContent {

        /* compiled from: FeesTableBottomSheet.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent$CustodyFeeData;", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent;", "title", "", "itemLabel", "itemCaption", "itemValue", "footer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getItemLabel", "getItemCaption", "getItemValue", "getFooter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class CustodyFeeData implements CustomContent {
            public static final int $stable = 0;
            private final String footer;
            private final String itemCaption;
            private final String itemLabel;
            private final String itemValue;
            private final String title;

            public static /* synthetic */ CustodyFeeData copy$default(CustodyFeeData custodyFeeData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = custodyFeeData.title;
                }
                if ((i & 2) != 0) {
                    str2 = custodyFeeData.itemLabel;
                }
                if ((i & 4) != 0) {
                    str3 = custodyFeeData.itemCaption;
                }
                if ((i & 8) != 0) {
                    str4 = custodyFeeData.itemValue;
                }
                if ((i & 16) != 0) {
                    str5 = custodyFeeData.footer;
                }
                String str6 = str5;
                String str7 = str3;
                return custodyFeeData.copy(str, str2, str7, str4, str6);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getItemLabel() {
                return this.itemLabel;
            }

            /* renamed from: component3, reason: from getter */
            public final String getItemCaption() {
                return this.itemCaption;
            }

            /* renamed from: component4, reason: from getter */
            public final String getItemValue() {
                return this.itemValue;
            }

            /* renamed from: component5, reason: from getter */
            public final String getFooter() {
                return this.footer;
            }

            public final CustodyFeeData copy(String title, String itemLabel, String itemCaption, String itemValue, String footer) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(itemLabel, "itemLabel");
                Intrinsics.checkNotNullParameter(itemValue, "itemValue");
                Intrinsics.checkNotNullParameter(footer, "footer");
                return new CustodyFeeData(title, itemLabel, itemCaption, itemValue, footer);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustodyFeeData)) {
                    return false;
                }
                CustodyFeeData custodyFeeData = (CustodyFeeData) other;
                return Intrinsics.areEqual(this.title, custodyFeeData.title) && Intrinsics.areEqual(this.itemLabel, custodyFeeData.itemLabel) && Intrinsics.areEqual(this.itemCaption, custodyFeeData.itemCaption) && Intrinsics.areEqual(this.itemValue, custodyFeeData.itemValue) && Intrinsics.areEqual(this.footer, custodyFeeData.footer);
            }

            public int hashCode() {
                int hashCode = ((this.title.hashCode() * 31) + this.itemLabel.hashCode()) * 31;
                String str = this.itemCaption;
                return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itemValue.hashCode()) * 31) + this.footer.hashCode();
            }

            public String toString() {
                return "CustodyFeeData(title=" + this.title + ", itemLabel=" + this.itemLabel + ", itemCaption=" + this.itemCaption + ", itemValue=" + this.itemValue + ", footer=" + this.footer + ")";
            }

            public CustodyFeeData(String title, String itemLabel, String str, String itemValue, String footer) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(itemLabel, "itemLabel");
                Intrinsics.checkNotNullParameter(itemValue, "itemValue");
                Intrinsics.checkNotNullParameter(footer, "footer");
                this.title = title;
                this.itemLabel = itemLabel;
                this.itemCaption = str;
                this.itemValue = itemValue;
                this.footer = footer;
            }

            public final String getFooter() {
                return this.footer;
            }

            public final String getItemCaption() {
                return this.itemCaption;
            }

            public final String getItemLabel() {
                return this.itemLabel;
            }

            public final String getItemValue() {
                return this.itemValue;
            }

            public final String getTitle() {
                return this.title;
            }
        }
    }
}
