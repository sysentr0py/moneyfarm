package com.moneyfarm.ui.common;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ComposeBottomSheetCollector.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u000e\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "dialogFragment", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "showBottomSheet", "value", "emit", "", "(Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UIContent", "CommonComposeBottomSheetFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposeBottomSheetCollector implements FlowCollector<UIContent> {
    public static final int $stable = 8;
    private BottomSheetDialogFragment dialogFragment;
    private final Fragment fragment;

    public ComposeBottomSheetCollector(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public /* bridge */ /* synthetic */ Object emit(UIContent uIContent, Continuation continuation) {
        return emit2(uIContent, (Continuation<? super Unit>) continuation);
    }

    /* compiled from: ComposeBottomSheetCollector.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B$\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0013\b\u0002\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "", "bottomSheetStyle", "Lcom/moneyfarm/ds/composables/BottomSheetStyle;", "content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Lcom/moneyfarm/ds/composables/BottomSheetStyle;Lkotlin/jvm/functions/Function2;)V", "getBottomSheetStyle", "()Lcom/moneyfarm/ds/composables/BottomSheetStyle;", "getContent", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "component1", "component2", "copy", "(Lcom/moneyfarm/ds/composables/BottomSheetStyle;Lkotlin/jvm/functions/Function2;)Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UIContent {
        public static final int $stable = 0;
        private final BottomSheetStyle bottomSheetStyle;
        private final Function2<Composer, Integer, Unit> content;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UIContent copy$default(UIContent uIContent, BottomSheetStyle bottomSheetStyle, Function2 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                bottomSheetStyle = uIContent.bottomSheetStyle;
            }
            if ((i & 2) != 0) {
                function2 = uIContent.content;
            }
            return uIContent.copy(bottomSheetStyle, function2);
        }

        /* renamed from: component1, reason: from getter */
        public final BottomSheetStyle getBottomSheetStyle() {
            return this.bottomSheetStyle;
        }

        public final Function2<Composer, Integer, Unit> component2() {
            return this.content;
        }

        public final UIContent copy(BottomSheetStyle bottomSheetStyle, Function2<? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(bottomSheetStyle, "bottomSheetStyle");
            Intrinsics.checkNotNullParameter(content, "content");
            return new UIContent(bottomSheetStyle, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIContent)) {
                return false;
            }
            UIContent uIContent = (UIContent) other;
            return this.bottomSheetStyle == uIContent.bottomSheetStyle && Intrinsics.areEqual(this.content, uIContent.content);
        }

        public int hashCode() {
            return (this.bottomSheetStyle.hashCode() * 31) + this.content.hashCode();
        }

        public String toString() {
            return "UIContent(bottomSheetStyle=" + this.bottomSheetStyle + ", content=" + this.content + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UIContent(BottomSheetStyle bottomSheetStyle, Function2<? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(bottomSheetStyle, "bottomSheetStyle");
            Intrinsics.checkNotNullParameter(content, "content");
            this.bottomSheetStyle = bottomSheetStyle;
            this.content = content;
        }

        public /* synthetic */ UIContent(BottomSheetStyle bottomSheetStyle, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? BottomSheetStyle.Default : bottomSheetStyle, function2);
        }

        public final BottomSheetStyle getBottomSheetStyle() {
            return this.bottomSheetStyle;
        }

        public final Function2<Composer, Integer, Unit> getContent() {
            return this.content;
        }
    }

    /* compiled from: ComposeBottomSheetCollector.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$CommonComposeBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "uiContent", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "getUiContent", "()Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "setUiContent", "(Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class CommonComposeBottomSheetFragment extends BottomSheetDialogFragment {
        public static final int $stable = 8;
        private UIContent uiContent;

        public final UIContent getUiContent() {
            return this.uiContent;
        }

        public final void setUiContent(UIContent uIContent) {
            this.uiContent = uIContent;
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setStyle(0, R.style.CustomComposeBottomSheetDialogTheme);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
            Intrinsics.checkNotNullExpressionValue(onCreateDialog, "onCreateDialog(...)");
            BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.setDismissWithAnimation(true);
                isNotAttached.disableCollapsedState(bottomSheetDialog);
                bottomSheetDialog.getBehavior().setMaxHeight((int) (getResources().getDisplayMetrics().heightPixels * 0.9d));
            }
            return onCreateDialog;
        }

        @Override // androidx.fragment.app.Fragment
        public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
            return composeView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Window window;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            view.setBackgroundColor(0);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setFlags(512, 512);
            }
            final int i = WindowInsetsCompat.toWindowInsetsCompat(requireActivity().getWindow().getDecorView().getRootWindowInsets()).getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
            ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1752765972, true, new Function2() { // from class: com.moneyfarm.ui.common.ComposeBottomSheetCollector$CommonComposeBottomSheetFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10;
                    onViewCreated$lambda$10 = ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated$lambda$10(ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$10;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10(final CommonComposeBottomSheetFragment commonComposeBottomSheetFragment, final int i, Composer composer, int i2) {
            ComposerKt.sourceInformation(composer, "C72@3247L1280,72@3232L1295:ComposeBottomSheetCollector.kt#u55aao");
            if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1752765972, i2, -1, "com.moneyfarm.ui.common.ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated.<anonymous> (ComposeBottomSheetCollector.kt:72)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-239784680, true, new Function2() { // from class: com.moneyfarm.ui.common.ComposeBottomSheetCollector$CommonComposeBottomSheetFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$10$lambda$9;
                        onViewCreated$lambda$10$lambda$9 = ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated$lambda$10$lambda$9(ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        return onViewCreated$lambda$10$lambda$9;
                    }
                }, composer, 54), composer, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10$lambda$9(final CommonComposeBottomSheetFragment commonComposeBottomSheetFragment, final int i, Composer composer, int i2) {
            ComposerKt.sourceInformation(composer, "C73@3285L1224,73@3269L1240:ComposeBottomSheetCollector.kt#u55aao");
            if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-239784680, i2, -1, "com.moneyfarm.ui.common.ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated.<anonymous>.<anonymous> (ComposeBottomSheetCollector.kt:73)");
                }
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1112855096, true, new Function2() { // from class: com.moneyfarm.ui.common.ComposeBottomSheetCollector$CommonComposeBottomSheetFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8;
                        onViewCreated$lambda$10$lambda$9$lambda$8 = ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated$lambda$10$lambda$9$lambda$8(ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        return onViewCreated$lambda$10$lambda$9$lambda$8;
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8(final CommonComposeBottomSheetFragment commonComposeBottomSheetFragment, int i, Composer composer, int i2) {
            PaddingValues m1218PaddingValuesa9UjIt4$default;
            BottomSheetStyle bottomSheetStyle;
            ComposerKt.sourceInformation(composer, "C77@3484L7,93@4355L21,94@4403L84,74@3311L1176:ComposeBottomSheetCollector.kt#u55aao");
            if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1112855096, i2, -1, "com.moneyfarm.ui.common.ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (ComposeBottomSheetCollector.kt:74)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, ((Density) consume).mo805toDpu2uoSUM(i), 7, null);
                UIContent uIContent = commonComposeBottomSheetFragment.uiContent;
                if ((uIContent != null ? uIContent.getBottomSheetStyle() : null) == BottomSheetStyle.Modal) {
                    m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null);
                } else {
                    m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 2, null);
                }
                PaddingValues paddingValues = m1218PaddingValuesa9UjIt4$default;
                UIContent uIContent2 = commonComposeBottomSheetFragment.uiContent;
                if (uIContent2 == null || (bottomSheetStyle = uIContent2.getBottomSheetStyle()) == null) {
                    bottomSheetStyle = BottomSheetStyle.Default;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 6924813, "CC(remember):ComposeBottomSheetCollector.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(commonComposeBottomSheetFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ui.common.ComposeBottomSheetCollector$CommonComposeBottomSheetFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5;
                            onViewCreated$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5 = ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5(ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.this);
                            return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BottomSheetContentKt.BottomSheetContent(m1225paddingqDBjuR0$default, paddingValues, null, bottomSheetStyle, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-960848111, true, new Function3() { // from class: com.moneyfarm.ui.common.ComposeBottomSheetCollector$CommonComposeBottomSheetFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7;
                        onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7 = ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7(ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5(CommonComposeBottomSheetFragment commonComposeBottomSheetFragment) {
            Dialog dialog = commonComposeBottomSheetFragment.getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7(CommonComposeBottomSheetFragment commonComposeBottomSheetFragment, ColumnScope BottomSheetContent, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
            ComposerKt.sourceInformation(composer, "C:ComposeBottomSheetCollector.kt#u55aao");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-960848111, i, -1, "com.moneyfarm.ui.common.ComposeBottomSheetCollector.CommonComposeBottomSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComposeBottomSheetCollector.kt:95)");
                }
                UIContent uIContent = commonComposeBottomSheetFragment.uiContent;
                Function2<Composer, Integer, Unit> content = uIContent != null ? uIContent.getContent() : null;
                if (content == null) {
                    composer.startReplaceGroup(1331002888);
                } else {
                    composer.startReplaceGroup(42935577);
                    ComposerKt.sourceInformation(composer, "95@4453L8");
                    content.invoke(composer, 0);
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final BottomSheetDialogFragment showBottomSheet(UIContent value) {
        CommonComposeBottomSheetFragment commonComposeBottomSheetFragment = new CommonComposeBottomSheetFragment();
        CommonComposeBottomSheetFragment commonComposeBottomSheetFragment2 = commonComposeBottomSheetFragment;
        this.dialogFragment = commonComposeBottomSheetFragment2;
        commonComposeBottomSheetFragment.show(this.fragment.getChildFragmentManager(), CommonComposeBottomSheetFragment.class.getSimpleName());
        commonComposeBottomSheetFragment.setUiContent(value);
        return commonComposeBottomSheetFragment2;
    }

    /* renamed from: emit, reason: avoid collision after fix types in other method */
    public Object emit2(UIContent uIContent, Continuation<? super Unit> continuation) {
        if (uIContent == null || showBottomSheet(uIContent) == null) {
            BottomSheetDialogFragment bottomSheetDialogFragment = this.dialogFragment;
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismissAllowingStateLoss();
            }
            this.dialogFragment = null;
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
