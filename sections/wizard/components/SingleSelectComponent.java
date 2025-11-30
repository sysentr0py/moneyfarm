package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.UiComponentScreenFormPageRecyclerActivityBinding;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.components.SingleSelectComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMSingleSelect;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.ScreenFormPageRecycler;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleSelectComponent.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0002 !B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J<\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0018\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c0\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "singleComponentModeEnabled", "", "showActionInSingleComponentMode", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupWeights", "contentWeight", "", "headerWeight", "setupCells", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMSingleSelect;", "expanded", "answers", "", "", "", "", "defaultAnswer", "Companion", "SingleSelectComponentPickerActivity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SingleSelectComponent extends AbsComponent {
    private static final int MAX = 5;
    private final UiComponentSimpleContainerBinding binding;
    private final HeaderSimpleMarkdown mHeader;
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean singleComponentModeEnabled() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SingleSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SingleSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimpleMarkdown headerSimpleMarkdown = new HeaderSimpleMarkdown(context, null, 0, 6, null);
        this.mHeader = headerSimpleMarkdown;
        this.itemView.setId(R.id.wizard_single_select_component);
        setup(headerSimpleMarkdown);
        binding.contentWrapper.setPadding(0, 0, 0, this.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin8));
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean showActionInSingleComponentMode() {
        List<Map<String, Object>> answers;
        VMComponent mComponent = getMComponent();
        VMSingleSelect vMSingleSelect = mComponent instanceof VMSingleSelect ? (VMSingleSelect) mComponent : null;
        return vMSingleSelect == null || (answers = vMSingleSelect.getAnswers()) == null || answers.size() > 5;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Object obj;
        String m12700smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMSingleSelect) {
            final String markdown = component.getHasMarkdown() ? component.getMarkdown() : MfS.INSTANCE.smithers(((VMSingleSelect) component).getCaption(), new MfSParam[0]);
            VMSingleSelect vMSingleSelect = (VMSingleSelect) component;
            final List<Map<String, Object>> answers = vMSingleSelect.getAnswers();
            if (answers == null) {
                return;
            }
            Object answer = vMSingleSelect.getAnswer();
            this.binding.contentWrapper.removeAllViews();
            this.binding.contentWrapper.addView(this.mHeader);
            HeaderBaseMarkdown.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            HeaderBaseMarkdown.setMarkdown$default(this.mHeader, markdown, 0, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight), 2, null);
            float f = 0.0f;
            float f2 = 1.0f;
            if (answers.size() > 5) {
                Object value = vMSingleSelect.getValue();
                if (value == null) {
                    vMSingleSelect.setValue(answer);
                } else {
                    answer = value;
                }
                Iterator<T> it = answers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (Intrinsics.areEqual(((Map) obj).get("id"), answer)) {
                            break;
                        }
                    }
                }
                Map map = (Map) obj;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context);
                this.binding.contentWrapper.addView(cellSelectionDetailed);
                MfS.Companion companion = MfS.INSTANCE;
                if (map != null) {
                    Object obj2 = map.get("title");
                    m12700smithersCeaDx_A = companion.smithers(obj2 instanceof String ? (String) obj2 : null, new MfSParam[0]);
                } else {
                    m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]);
                }
                cellSelectionDetailed.setText(m12700smithersCeaDx_A);
                CellSelectionDetailed.showChevron$default(cellSelectionDetailed, false, 1, null);
                cellSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.SingleSelectComponent$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SingleSelectComponent.setupComponent$lambda$4(SingleSelectComponent.this, component, markdown, answers, view);
                    }
                });
                if (getParent().singleComponentMode()) {
                    f2 = 0.0f;
                    f = 1.0f;
                }
                f2 = 0.0f;
            } else {
                setupCells(vMSingleSelect, getParent().singleComponentMode(), answers, answer);
                if (getParent().singleComponentMode()) {
                    f = 1.0f;
                }
                f2 = 0.0f;
            }
            setupWeights(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$4(SingleSelectComponent singleSelectComponent, final VMComponent vMComponent, String str, List list, View view) {
        SingleSelectComponentPickerActivity.INSTANCE.launch(singleSelectComponent.itemView.getContext(), vMComponent.getTitle(), str, list, ((VMSingleSelect) vMComponent).getValue(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.SingleSelectComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SingleSelectComponent.setupComponent$lambda$4$lambda$3(VMComponent.this, obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$4$lambda$3(VMComponent vMComponent, Object obj) {
        ((VMSingleSelect) vMComponent).setValue(obj);
        return Unit.INSTANCE;
    }

    private final void setupWeights(float contentWeight, float headerWeight) {
        ViewGroup.LayoutParams layoutParams = this.binding.contentWrapper.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).weight = contentWeight;
        ViewGroup.LayoutParams layoutParams2 = this.mHeader.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).weight = headerWeight;
    }

    private final void setupCells(final VMSingleSelect component, final boolean expanded, List<? extends Map<String, ? extends Object>> answers, Object defaultAnswer) {
        Object obj;
        Object value = component.getValue();
        if (value == null) {
            component.setValue(defaultAnswer);
        } else {
            defaultAnswer = value;
        }
        List<? extends Map<String, ? extends Object>> list = answers;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (Intrinsics.areEqual(((Map) obj).get("id"), defaultAnswer)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Map map = (Map) obj;
        if (map == null || map.isEmpty()) {
            component.onClearStorage();
        }
        final ArrayList arrayList = new ArrayList();
        final int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final Map map2 = (Map) obj2;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            arrayList.add(i, new CellSelectionDetailed(context));
            this.binding.contentWrapper.addView((View) arrayList.get(i));
            CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) arrayList.get(i);
            MfS.Companion companion = MfS.INSTANCE;
            Object obj3 = map2.get("title");
            cellSelectionDetailed.setText(companion.smithers(obj3 instanceof String ? (String) obj3 : null, new MfSParam[0]));
            boolean areEqual = Intrinsics.areEqual(map, map2);
            ((CellSelectionDetailed) arrayList.get(i)).showRadioButton(areEqual, areEqual && expanded);
            ((CellSelectionDetailed) arrayList.get(i)).setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.SingleSelectComponent$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleSelectComponent.setupCells$lambda$9$lambda$8(arrayList, component, map2, expanded, this, i, view);
                }
            });
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCells$lambda$9$lambda$8(List list, VMSingleSelect vMSingleSelect, Map map, boolean z, SingleSelectComponent singleSelectComponent, int i, View view) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) it.next();
            CellSelectionDetailed.showRadioButton$default(cellSelectionDetailed, Intrinsics.areEqual(cellSelectionDetailed, list.get(i)), false, 2, null);
        }
        vMSingleSelect.setValue(map.get("id"));
        if (!z || singleSelectComponent.showActionInSingleComponentMode()) {
            return;
        }
        singleSelectComponent.getParent().onNext();
    }

    /* compiled from: SingleSelectComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "SingleSelectComponentPickerFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SingleSelectComponentPickerActivity extends MfAbsPinActivity {
        private static List<? extends Map<String, ? extends Object>> sAnswers;
        private static Function1<Object, Unit> sOnItemSelected;
        private static Object sSelectedAnswer;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static String sQuestion = "";
        private static String sMarkdown = "";

        /* compiled from: SingleSelectComponent.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f0\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u00012\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u001b0\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR.\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity$Companion;", "", "<init>", "()V", "sQuestion", "", "getSQuestion$app_playStoreRelease", "()Ljava/lang/String;", "setSQuestion$app_playStoreRelease", "(Ljava/lang/String;)V", "sMarkdown", "getSMarkdown$app_playStoreRelease", "setSMarkdown$app_playStoreRelease", "sAnswers", "", "", "getSAnswers$app_playStoreRelease", "()Ljava/util/List;", "setSAnswers$app_playStoreRelease", "(Ljava/util/List;)V", "sSelectedAnswer", "getSSelectedAnswer$app_playStoreRelease", "()Ljava/lang/Object;", "setSSelectedAnswer$app_playStoreRelease", "(Ljava/lang/Object;)V", "sOnItemSelected", "Lkotlin/Function1;", "", "getSOnItemSelected$app_playStoreRelease", "()Lkotlin/jvm/functions/Function1;", "setSOnItemSelected$app_playStoreRelease", "(Lkotlin/jvm/functions/Function1;)V", "launch", "context", "Landroid/content/Context;", "question", "markdown", "answers", "selectedAnswer", "onItemSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getSQuestion$app_playStoreRelease() {
                return SingleSelectComponentPickerActivity.sQuestion;
            }

            public final void setSQuestion$app_playStoreRelease(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                SingleSelectComponentPickerActivity.sQuestion = str;
            }

            public final String getSMarkdown$app_playStoreRelease() {
                return SingleSelectComponentPickerActivity.sMarkdown;
            }

            public final void setSMarkdown$app_playStoreRelease(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                SingleSelectComponentPickerActivity.sMarkdown = str;
            }

            public final List<Map<String, Object>> getSAnswers$app_playStoreRelease() {
                return SingleSelectComponentPickerActivity.sAnswers;
            }

            public final void setSAnswers$app_playStoreRelease(List<? extends Map<String, ? extends Object>> list) {
                SingleSelectComponentPickerActivity.sAnswers = list;
            }

            public final Object getSSelectedAnswer$app_playStoreRelease() {
                return SingleSelectComponentPickerActivity.sSelectedAnswer;
            }

            public final void setSSelectedAnswer$app_playStoreRelease(Object obj) {
                SingleSelectComponentPickerActivity.sSelectedAnswer = obj;
            }

            public final Function1<Object, Unit> getSOnItemSelected$app_playStoreRelease() {
                return SingleSelectComponentPickerActivity.sOnItemSelected;
            }

            public final void setSOnItemSelected$app_playStoreRelease(Function1<Object, Unit> function1) {
                SingleSelectComponentPickerActivity.sOnItemSelected = function1;
            }

            public final void launch(Context context, String question, String markdown, List<? extends Map<String, ? extends Object>> answers, Object selectedAnswer, Function1<Object, Unit> onItemSelected) {
                Intrinsics.checkNotNullParameter(question, "question");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                Intrinsics.checkNotNullParameter(answers, "answers");
                Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
                if (context == null) {
                    return;
                }
                setSQuestion$app_playStoreRelease(question);
                setSMarkdown$app_playStoreRelease(markdown);
                setSAnswers$app_playStoreRelease(answers);
                setSSelectedAnswer$app_playStoreRelease(selectedAnswer);
                setSOnItemSelected$app_playStoreRelease(onItemSelected);
                context.startActivity(new Intent(context, (Class<?>) SingleSelectComponentPickerActivity.class));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, SingleSelectComponentPickerFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
        }

        /* compiled from: SingleSelectComponent.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupItems", "", "recyclerPage", "Lcom/moneyfarm/ui/ScreenFormPageRecycler;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class SingleSelectComponentPickerFragment extends MfAbsFragment {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;

            /* compiled from: SingleSelectComponent.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final SingleSelectComponentPickerFragment newInstance() {
                    Bundle bundle = new Bundle();
                    SingleSelectComponentPickerFragment singleSelectComponentPickerFragment = new SingleSelectComponentPickerFragment();
                    singleSelectComponentPickerFragment.setArguments(bundle);
                    return singleSelectComponentPickerFragment;
                }
            }

            @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
            public TrackableScreen getTrackableScreen() {
                return TrackableScreen.UnknownScreen;
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                UiComponentScreenFormPageRecyclerActivityBinding inflate = UiComponentScreenFormPageRecyclerActivityBinding.inflate(inflater, container, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                LinearLayout root = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                onInflateView(root);
                MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
                inflate.recyclerPage.setHeaderPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin20), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
                inflate.recyclerPage.setHeaderSubtitle(SingleSelectComponentPickerActivity.INSTANCE.getSQuestion$app_playStoreRelease());
                inflate.recyclerPage.setHeaderMarkdown(SingleSelectComponentPickerActivity.INSTANCE.getSMarkdown$app_playStoreRelease(), Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight));
                ButtonSimple.setText$default(inflate.btnConfirm, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17626getWizardCommonConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
                inflate.btnConfirm.setVisibility(0);
                inflate.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SingleSelectComponent.SingleSelectComponentPickerActivity.SingleSelectComponentPickerFragment.onCreateView$lambda$0(SingleSelectComponent.SingleSelectComponentPickerActivity.SingleSelectComponentPickerFragment.this, view);
                    }
                });
                ScreenFormPageRecycler recyclerPage = inflate.recyclerPage;
                Intrinsics.checkNotNullExpressionValue(recyclerPage, "recyclerPage");
                setupItems(recyclerPage);
                LinearLayout root2 = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                return root2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void onCreateView$lambda$0(SingleSelectComponentPickerFragment singleSelectComponentPickerFragment, View view) {
                Function1<Object, Unit> sOnItemSelected$app_playStoreRelease = SingleSelectComponentPickerActivity.INSTANCE.getSOnItemSelected$app_playStoreRelease();
                if (sOnItemSelected$app_playStoreRelease != null) {
                    sOnItemSelected$app_playStoreRelease.invoke(SingleSelectComponentPickerActivity.INSTANCE.getSSelectedAnswer$app_playStoreRelease());
                }
                SingleSelectComponentPickerActivity.INSTANCE.setSSelectedAnswer$app_playStoreRelease("");
                FragmentActivity activity = singleSelectComponentPickerFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            private final void setupItems(ScreenFormPageRecycler recyclerPage) {
                ArrayList arrayList = new ArrayList();
                List<Map<String, Object>> sAnswers$app_playStoreRelease = SingleSelectComponentPickerActivity.INSTANCE.getSAnswers$app_playStoreRelease();
                if (sAnswers$app_playStoreRelease != null) {
                    Iterator<T> it = sAnswers$app_playStoreRelease.iterator();
                    while (it.hasNext()) {
                        Map map = (Map) it.next();
                        Object obj = map.get("id");
                        if (obj != null) {
                            arrayList.add(new SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1(map, obj, recyclerPage));
                        }
                    }
                }
                recyclerPage.setItems(arrayList);
            }
        }
    }
}
