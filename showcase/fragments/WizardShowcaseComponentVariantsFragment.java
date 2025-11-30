package com.moneyfarm.showcase.fragments;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenWizardshowcaseListBinding;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import com.moneyfarm.ui.CellSelectionDetailed;
import defpackage.TYPE_HEADER;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* compiled from: WizardShowcaseComponentVariantsFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "showcaseViewModel", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel;", "showcaseItemObserver", "Landroidx/lifecycle/Observer;", "", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "binding", "Lcom/moneyfarm/databinding/ScreenWizardshowcaseListBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onViewCreated", "", "view", "Companion", "Adapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardShowcaseComponentVariantsFragment extends MfAbsFragment {
    private static final String PREF_KEY = "PREF_KEY";
    private static final String PREF_TITLE = "PREF_TITLE";
    private ScreenWizardshowcaseListBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final WizardShowcaseViewModel showcaseViewModel = (WizardShowcaseViewModel) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.class), null, new Function0() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentVariantsFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ParametersHolder showcaseViewModel$lambda$0;
            showcaseViewModel$lambda$0 = WizardShowcaseComponentVariantsFragment.showcaseViewModel$lambda$0(WizardShowcaseComponentVariantsFragment.this);
            return showcaseViewModel$lambda$0;
        }
    });
    private final Observer<List<WizardShowcaseViewModel.ShowcaseItem>> showcaseItemObserver = new Observer() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentVariantsFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            WizardShowcaseComponentVariantsFragment.showcaseItemObserver$lambda$1(WizardShowcaseComponentVariantsFragment.this, (List) obj);
        }
    };

    /* compiled from: WizardShowcaseComponentVariantsFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment$Companion;", "", "<init>", "()V", WizardShowcaseComponentVariantsFragment.PREF_KEY, "", WizardShowcaseComponentVariantsFragment.PREF_TITLE, "show", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "item", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseComponent;", "getInstance", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment;", "key", "title", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void show(FragmentActivity activity, WizardShowcaseViewModel.ShowcaseComponent item) {
            FragmentManager supportFragmentManager;
            FragmentTransaction beginTransaction;
            FragmentTransaction replace;
            FragmentTransaction addToBackStack;
            Intrinsics.checkNotNullParameter(item, "item");
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (beginTransaction = supportFragmentManager.beginTransaction()) == null || (replace = beginTransaction.replace(R.id.mainContent, getInstance(item.getKey(), item.getTitle()))) == null || (addToBackStack = replace.addToBackStack("showcaseComponentVariants")) == null) {
                return;
            }
            addToBackStack.commit();
        }

        private final WizardShowcaseComponentVariantsFragment getInstance(String key, String title) {
            WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment = new WizardShowcaseComponentVariantsFragment();
            Bundle bundle = new Bundle();
            bundle.putString(WizardShowcaseComponentVariantsFragment.PREF_KEY, key);
            bundle.putString(WizardShowcaseComponentVariantsFragment.PREF_TITLE, title);
            wizardShowcaseComponentVariantsFragment.setArguments(bundle);
            return wizardShowcaseComponentVariantsFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder showcaseViewModel$lambda$0(WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment) {
        return ParametersHolderKt.parametersOf(LifecycleOwnerKt.getLifecycleScope(wizardShowcaseComponentVariantsFragment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showcaseItemObserver$lambda$1(WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = wizardShowcaseComponentVariantsFragment.binding;
        if (screenWizardshowcaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenWizardshowcaseListBinding = null;
        }
        RecyclerView.Adapter adapter = screenWizardshowcaseListBinding.showcaseList.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.moneyfarm.showcase.fragments.WizardShowcaseComponentVariantsFragment.Adapter");
        ((Adapter) adapter).setItems(it);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenWizardshowcaseListBinding inflate = ScreenWizardshowcaseListBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        onInflateView(root);
        WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment = this;
        Bundle arguments = getArguments();
        MfAbsFragment.setupToolbar$default(wizardShowcaseComponentVariantsFragment, "Wizard " + (arguments != null ? arguments.getString(PREF_TITLE) : null), false, 2, null);
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding2 = this.binding;
        if (screenWizardshowcaseListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenWizardshowcaseListBinding = screenWizardshowcaseListBinding2;
        }
        LinearLayout root2 = screenWizardshowcaseListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding = this.binding;
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding2 = null;
        if (screenWizardshowcaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenWizardshowcaseListBinding = null;
        }
        screenWizardshowcaseListBinding.showcaseList.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        ScreenWizardshowcaseListBinding screenWizardshowcaseListBinding3 = this.binding;
        if (screenWizardshowcaseListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenWizardshowcaseListBinding2 = screenWizardshowcaseListBinding3;
        }
        screenWizardshowcaseListBinding2.showcaseList.setAdapter(new Adapter(this, new Function1() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentVariantsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = WizardShowcaseComponentVariantsFragment.onViewCreated$lambda$2(WizardShowcaseComponentVariantsFragment.this, (WizardShowcaseViewModel.ShowcaseItem) obj);
                return onViewCreated$lambda$2;
            }
        }));
        this.showcaseViewModel.getShowcaseItemsLiveData().observe(getViewLifecycleOwner(), this.showcaseItemObserver);
        WizardShowcaseViewModel wizardShowcaseViewModel = this.showcaseViewModel;
        AssetManager assets = getResources().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(PREF_KEY)) == null) {
            throw new IllegalArgumentException("Component key must not be null");
        }
        wizardShowcaseViewModel.getShowcaseComponentVariants(assets, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment, WizardShowcaseViewModel.ShowcaseItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WizardShowcaseComponentDetailFragment.INSTANCE.show(wizardShowcaseComponentVariantsFragment.getActivity(), it);
        return Unit.INSTANCE;
    }

    /* compiled from: WizardShowcaseComponentVariantsFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001aB\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ \u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J \u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0015H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment$Adapter$ViewHolder;", "Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment;", "callback", "Lkotlin/Function1;", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "", "<init>", "(Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment;Lkotlin/jvm/functions/Function1;)V", "value", "", "items", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", "position", "ViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public final class Adapter extends RecyclerView.Adapter<ViewHolder> {
        private final Function1<WizardShowcaseViewModel.ShowcaseItem, Unit> callback;
        private List<WizardShowcaseViewModel.ShowcaseItem> items;
        final /* synthetic */ WizardShowcaseComponentVariantsFragment this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public Adapter(WizardShowcaseComponentVariantsFragment wizardShowcaseComponentVariantsFragment, Function1<? super WizardShowcaseViewModel.ShowcaseItem, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.this$0 = wizardShowcaseComponentVariantsFragment;
            this.callback = callback;
            this.items = CollectionsKt.emptyList();
        }

        public final List<WizardShowcaseViewModel.ShowcaseItem> getItems() {
            return this.items;
        }

        public final void setItems(List<WizardShowcaseViewModel.ShowcaseItem> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.items = value;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolder(this, new CellSelectionDetailed(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.items.get(position), this.callback);
        }

        /* compiled from: WizardShowcaseComponentVariantsFragment.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment$Adapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "<init>", "(Lcom/moneyfarm/showcase/fragments/WizardShowcaseComponentVariantsFragment$Adapter;Lcom/moneyfarm/ui/CellSelectionDetailed;)V", "bind", "", "showcaseItem", "Lcom/moneyfarm/showcase/WizardShowcaseViewModel$ShowcaseItem;", "callback", "Lkotlin/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public final class ViewHolder extends RecyclerView.ViewHolder {
            final /* synthetic */ Adapter this$0;
            private final CellSelectionDetailed view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(Adapter adapter, CellSelectionDetailed view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0 = adapter;
                this.view = view;
                TYPE_HEADER.setRecyclerViewLayoutParams(view);
            }

            public final void bind(final WizardShowcaseViewModel.ShowcaseItem showcaseItem, final Function1<? super WizardShowcaseViewModel.ShowcaseItem, Unit> callback) {
                Intrinsics.checkNotNullParameter(showcaseItem, "showcaseItem");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CellSelectionDetailed.setHeader$default(this.view, showcaseItem.getTitle(), false, 2, null);
                CellSelectionDetailed.setFooter$default(this.view, showcaseItem.getSubtitle(), false, 2, null);
                this.view.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.showcase.fragments.WizardShowcaseComponentVariantsFragment$Adapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function1.this.invoke(showcaseItem);
                    }
                });
            }
        }
    }
}
