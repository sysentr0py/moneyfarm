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
import com.moneyfarm.sections.wizard.components.MultiSelectComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMMultiSelect;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.ScreenFormPageRecycler;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiSelectComponent.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J0\u0010\u0016\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "mCells", "", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "mIncompatibilities", "", "", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getItemTitle", "", "answers", "", "", "value", "Companion", "MultiSelectComponentPickerActivity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MultiSelectComponent extends AbsComponent {
    private static final int MAX = 5;
    private final List<CellSelectionDetailed> mCells;
    private final HeaderSimpleMarkdown mHeader;
    private final Set<Object> mIncompatibilities;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MultiSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public MultiSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimpleMarkdown headerSimpleMarkdown = new HeaderSimpleMarkdown(context, null, 0, 6, null);
        this.mHeader = headerSimpleMarkdown;
        this.mIncompatibilities = new LinkedHashSet();
        this.itemView.setId(R.id.wizard_multi_select_component);
        setup(headerSimpleMarkdown);
        binding.contentWrapper.setPadding(0, 0, 0, binding.getRoot().getResources().getDimensionPixelSize(R.dimen.CommonMargin8));
        binding.contentWrapper.addView(headerSimpleMarkdown);
        this.mCells = new ArrayList();
        for (int i = 0; i < 5; i++) {
            List<CellSelectionDetailed> list = this.mCells;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            list.add(new CellSelectionDetailed(context2));
            binding.contentWrapper.addView(this.mCells.get(i));
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMMultiSelect) {
            final String markdown = component.getHasMarkdown() ? component.getMarkdown() : MfS.INSTANCE.smithers(((VMMultiSelect) component).getCaption(), new MfSParam[0]);
            VMMultiSelect vMMultiSelect = (VMMultiSelect) component;
            final List<Map<String, Object>> answers = vMMultiSelect.getAnswers();
            if (answers == null) {
                return;
            }
            HeaderBaseMarkdown.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            HeaderBaseMarkdown.setMarkdown$default(this.mHeader, markdown, 0, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight), 2, null);
            List<Object> value = vMMultiSelect.getValue();
            if (value.isEmpty()) {
                value = vMMultiSelect.getPreselectedValue();
            }
            final List mutableList = CollectionsKt.toMutableList((Collection) value);
            if (answers.size() > 5) {
                for (int i = 1; i < 5; i++) {
                    this.mCells.get(i).setVisibility(8);
                }
                setupComponent$setItemTitle(this, answers, mutableList);
                CellSelectionDetailed.showChevron$default(this.mCells.get(0), false, 1, null);
                this.mCells.get(0).setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.MultiSelectComponent$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MultiSelectComponent.setupComponent$lambda$2(MultiSelectComponent.this, component, markdown, answers, mutableList, view);
                    }
                });
                return;
            }
            for (final int i2 = 0; i2 < 5; i2++) {
                Map map = (Map) CollectionsKt.getOrNull(answers, i2);
                if (map == null) {
                    this.mCells.get(i2).setVisibility(8);
                } else {
                    final Object obj = map.get("id");
                    if (obj != null) {
                        CellSelectionDetailed cellSelectionDetailed = this.mCells.get(i2);
                        MfS.Companion companion = MfS.INSTANCE;
                        Object obj2 = map.get("title");
                        cellSelectionDetailed.setText(companion.smithers(obj2 instanceof String ? (String) obj2 : null, new MfSParam[0]));
                        this.mCells.get(i2).showCheckbox(mutableList.contains(obj));
                        final List<Map<String, Object>> list = answers;
                        answers = list;
                        this.mCells.get(i2).setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.MultiSelectComponent$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MultiSelectComponent.setupComponent$lambda$4(mutableList, obj, component, this, i2, list, view);
                            }
                        });
                        this.mCells.get(i2).setVisibility(0);
                    }
                }
            }
            VMMultiSelect.INSTANCE.checkIncompatibilities(answers, vMMultiSelect.getValue(), this.mIncompatibilities);
        }
    }

    private static final void setupComponent$setItemTitle(MultiSelectComponent multiSelectComponent, List<? extends Map<String, ? extends Object>> list, List<Object> list2) {
        multiSelectComponent.mCells.get(0).setText(multiSelectComponent.getItemTitle(list, list2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$2(final MultiSelectComponent multiSelectComponent, final VMComponent vMComponent, String str, final List list, final List list2, View view) {
        MultiSelectComponentPickerActivity.INSTANCE.launch(multiSelectComponent.itemView.getContext(), vMComponent.getTitle(), str, list, list2, new Function1() { // from class: com.moneyfarm.sections.wizard.components.MultiSelectComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = MultiSelectComponent.setupComponent$lambda$2$lambda$1(list2, vMComponent, multiSelectComponent, list, (List) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$2$lambda$1(List list, VMComponent vMComponent, MultiSelectComponent multiSelectComponent, List list2, List answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        list.clear();
        list.addAll(answers);
        setupComponent$setItemTitle(multiSelectComponent, list2, list);
        ((VMMultiSelect) vMComponent).setValue(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$4(List list, Object obj, VMComponent vMComponent, MultiSelectComponent multiSelectComponent, int i, List list2, View view) {
        if (list.contains(obj)) {
            list.remove(obj);
        } else {
            list.add(obj);
        }
        VMMultiSelect vMMultiSelect = (VMMultiSelect) vMComponent;
        vMMultiSelect.setValue(list);
        multiSelectComponent.mCells.get(i).showCheckbox(list.contains(obj));
        VMMultiSelect.INSTANCE.checkIncompatibilities(list2, vMMultiSelect.getValue(), multiSelectComponent.mIncompatibilities);
        int i2 = 0;
        for (Object obj2 : multiSelectComponent.mCells) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) obj2;
            Set<Object> set = multiSelectComponent.mIncompatibilities;
            cellSelectionDetailed.enabled(!CollectionsKt.contains(set, ((Map) CollectionsKt.getOrNull(list2, i2)) != null ? r2.get("id") : null));
            i2 = i3;
        }
    }

    private final String getItemTitle(List<? extends Map<String, ? extends Object>> answers, List<Object> value) {
        if (value.isEmpty()) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]);
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = answers.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (CollectionsKt.contains(value, map.get("id"))) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                MfS.Companion companion = MfS.INSTANCE;
                Object obj = map.get("title");
                sb.append(companion.smithers(obj instanceof String ? (String) obj : null, new MfSParam[0]));
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* compiled from: MultiSelectComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent$MultiSelectComponentPickerActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "MultiSelectComponentPickerFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class MultiSelectComponentPickerActivity extends MfAbsPinActivity {
        private static List<? extends Map<String, ? extends Object>> sAnswers;
        private static Function1<? super List<Object>, Unit> sOnItemsSelected;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static String sQuestion = "";
        private static String sMarkdown = "";
        private static List<Object> sSelectedAnswers = new ArrayList();

        /* compiled from: MultiSelectComponent.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0015\u0012\u0004\u0012\u00020\u001a0\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR.\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000f\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R.\u0010\u0018\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0015\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent$MultiSelectComponentPickerActivity$Companion;", "", "<init>", "()V", "sQuestion", "", "getSQuestion$app_playStoreRelease", "()Ljava/lang/String;", "setSQuestion$app_playStoreRelease", "(Ljava/lang/String;)V", "sMarkdown", "getSMarkdown$app_playStoreRelease", "setSMarkdown$app_playStoreRelease", "sAnswers", "", "", "getSAnswers$app_playStoreRelease", "()Ljava/util/List;", "setSAnswers$app_playStoreRelease", "(Ljava/util/List;)V", "sSelectedAnswers", "", "getSSelectedAnswers$app_playStoreRelease", "setSSelectedAnswers$app_playStoreRelease", "sOnItemsSelected", "Lkotlin/Function1;", "", "getSOnItemsSelected$app_playStoreRelease", "()Lkotlin/jvm/functions/Function1;", "setSOnItemsSelected$app_playStoreRelease", "(Lkotlin/jvm/functions/Function1;)V", "launch", "context", "Landroid/content/Context;", "question", "markdown", "answers", "selectedAnswers", "onItemsSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getSQuestion$app_playStoreRelease() {
                return MultiSelectComponentPickerActivity.sQuestion;
            }

            public final void setSQuestion$app_playStoreRelease(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                MultiSelectComponentPickerActivity.sQuestion = str;
            }

            public final String getSMarkdown$app_playStoreRelease() {
                return MultiSelectComponentPickerActivity.sMarkdown;
            }

            public final void setSMarkdown$app_playStoreRelease(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                MultiSelectComponentPickerActivity.sMarkdown = str;
            }

            public final List<Map<String, Object>> getSAnswers$app_playStoreRelease() {
                return MultiSelectComponentPickerActivity.sAnswers;
            }

            public final void setSAnswers$app_playStoreRelease(List<? extends Map<String, ? extends Object>> list) {
                MultiSelectComponentPickerActivity.sAnswers = list;
            }

            public final List<Object> getSSelectedAnswers$app_playStoreRelease() {
                return MultiSelectComponentPickerActivity.sSelectedAnswers;
            }

            public final void setSSelectedAnswers$app_playStoreRelease(List<Object> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                MultiSelectComponentPickerActivity.sSelectedAnswers = list;
            }

            public final Function1<List<Object>, Unit> getSOnItemsSelected$app_playStoreRelease() {
                return MultiSelectComponentPickerActivity.sOnItemsSelected;
            }

            public final void setSOnItemsSelected$app_playStoreRelease(Function1<? super List<Object>, Unit> function1) {
                MultiSelectComponentPickerActivity.sOnItemsSelected = function1;
            }

            public final void launch(Context context, String question, String markdown, List<? extends Map<String, ? extends Object>> answers, List<Object> selectedAnswers, Function1<? super List<Object>, Unit> onItemsSelected) {
                Intrinsics.checkNotNullParameter(question, "question");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                Intrinsics.checkNotNullParameter(answers, "answers");
                Intrinsics.checkNotNullParameter(selectedAnswers, "selectedAnswers");
                Intrinsics.checkNotNullParameter(onItemsSelected, "onItemsSelected");
                if (context == null) {
                    return;
                }
                setSQuestion$app_playStoreRelease(question);
                setSMarkdown$app_playStoreRelease(markdown);
                setSAnswers$app_playStoreRelease(answers);
                getSSelectedAnswers$app_playStoreRelease().clear();
                getSSelectedAnswers$app_playStoreRelease().addAll(selectedAnswers);
                setSOnItemsSelected$app_playStoreRelease(onItemsSelected);
                context.startActivity(new Intent(context, (Class<?>) MultiSelectComponentPickerActivity.class));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, MultiSelectComponentPickerFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
        }

        /* compiled from: MultiSelectComponent.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent$MultiSelectComponentPickerActivity$MultiSelectComponentPickerFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupItems", "", "recyclerPage", "Lcom/moneyfarm/ui/ScreenFormPageRecycler;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class MultiSelectComponentPickerFragment extends MfAbsFragment {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;

            /* compiled from: MultiSelectComponent.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent$MultiSelectComponentPickerActivity$MultiSelectComponentPickerFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/wizard/components/MultiSelectComponent$MultiSelectComponentPickerActivity$MultiSelectComponentPickerFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final MultiSelectComponentPickerFragment newInstance() {
                    Bundle bundle = new Bundle();
                    MultiSelectComponentPickerFragment multiSelectComponentPickerFragment = new MultiSelectComponentPickerFragment();
                    multiSelectComponentPickerFragment.setArguments(bundle);
                    return multiSelectComponentPickerFragment;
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
                inflate.recyclerPage.setHeaderSubtitle(MultiSelectComponentPickerActivity.INSTANCE.getSQuestion$app_playStoreRelease());
                inflate.recyclerPage.setHeaderMarkdown(MultiSelectComponentPickerActivity.INSTANCE.getSMarkdown$app_playStoreRelease(), Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight));
                ButtonSimple.setText$default(inflate.btnConfirm, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17626getWizardCommonConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
                inflate.btnConfirm.setVisibility(0);
                inflate.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.MultiSelectComponent$MultiSelectComponentPickerActivity$MultiSelectComponentPickerFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MultiSelectComponent.MultiSelectComponentPickerActivity.MultiSelectComponentPickerFragment.onCreateView$lambda$0(MultiSelectComponent.MultiSelectComponentPickerActivity.MultiSelectComponentPickerFragment.this, view);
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
            public static final void onCreateView$lambda$0(MultiSelectComponentPickerFragment multiSelectComponentPickerFragment, View view) {
                Function1<List<Object>, Unit> sOnItemsSelected$app_playStoreRelease = MultiSelectComponentPickerActivity.INSTANCE.getSOnItemsSelected$app_playStoreRelease();
                if (sOnItemsSelected$app_playStoreRelease != null) {
                    sOnItemsSelected$app_playStoreRelease.invoke(MultiSelectComponentPickerActivity.INSTANCE.getSSelectedAnswers$app_playStoreRelease());
                }
                MultiSelectComponentPickerActivity.INSTANCE.getSSelectedAnswers$app_playStoreRelease().clear();
                FragmentActivity activity = multiSelectComponentPickerFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            private final void setupItems(ScreenFormPageRecycler recyclerPage) {
                ScreenFormPageRecycler screenFormPageRecycler;
                List<Map<String, Object>> sAnswers$app_playStoreRelease = MultiSelectComponentPickerActivity.INSTANCE.getSAnswers$app_playStoreRelease();
                if (sAnswers$app_playStoreRelease == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it = sAnswers$app_playStoreRelease.iterator();
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    Object obj = map.get("id");
                    if (obj == null) {
                        screenFormPageRecycler = recyclerPage;
                    } else {
                        screenFormPageRecycler = recyclerPage;
                        arrayList.add(new MultiSelectComponent$MultiSelectComponentPickerActivity$MultiSelectComponentPickerFragment$setupItems$1$1(map, obj, linkedHashSet, screenFormPageRecycler, sAnswers$app_playStoreRelease));
                    }
                    recyclerPage = screenFormPageRecycler;
                }
                VMMultiSelect.INSTANCE.checkIncompatibilities(sAnswers$app_playStoreRelease, MultiSelectComponentPickerActivity.INSTANCE.getSSelectedAnswers$app_playStoreRelease(), linkedHashSet);
                recyclerPage.setItems(arrayList);
            }
        }
    }
}
