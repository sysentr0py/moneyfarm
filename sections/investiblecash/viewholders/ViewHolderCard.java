package com.moneyfarm.sections.investiblecash.viewholders;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.PopupMenu;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestibleCashCardBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.investiblecash.models.CardUiModel;
import com.moneyfarm.ui.BlurTextView;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderCard.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderCard;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestibleCashCardBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestibleCashCardBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/investiblecash/models/CardUiModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderCard extends RecyclerView.ViewHolder {
    private final EntryInvestibleCashCardBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderCard(EntryInvestibleCashCardBinding entryInvestibleCashCardBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryInvestibleCashCardBinding);
    }

    private ViewHolderCard(EntryInvestibleCashCardBinding entryInvestibleCashCardBinding) {
        super(entryInvestibleCashCardBinding.getRoot());
        this.binding = entryInvestibleCashCardBinding;
    }

    /* compiled from: ViewHolderCard.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderCard$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderCard;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderCard get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestibleCashCardBinding inflate = EntryInvestibleCashCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderCard(inflate, null);
        }
    }

    public final void bind(CardUiModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EntryInvestibleCashCardBinding entryInvestibleCashCardBinding = this.binding;
        entryInvestibleCashCardBinding.cardType.setText(model.getType());
        entryInvestibleCashCardBinding.cardName.setText(model.getName());
        BlurTextView blurTextView = entryInvestibleCashCardBinding.cardAmount;
        boolean z = true;
        blurTextView.setBlurSupport(true);
        blurTextView.setText(model.getAmount(), Boolean.valueOf(model.getPrivateMode()));
        final ImageView imageView = entryInvestibleCashCardBinding.cardMenuIcon;
        Intrinsics.checkNotNull(imageView);
        ImageView imageView2 = imageView;
        final List<Pair<String, Function1<View, Unit>>> menuEntries = model.getMenuEntries();
        List<Pair<String, Function1<View, Unit>>> list = menuEntries;
        if (list == null || list.isEmpty()) {
            menuEntries = null;
        }
        if (menuEntries != null) {
            DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("more-vertical"), 24, 3, R.color.AccentBasePrimaryRegular);
            final PopupMenu popupMenu$default = isNotAttached.getPopupMenu$default(imageView2, 0, 2, null);
            Iterator<T> it = menuEntries.iterator();
            while (it.hasNext()) {
                popupMenu$default.getMenu().add((CharSequence) ((Pair) it.next()).getFirst());
            }
            popupMenu$default.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.investiblecash.viewholders.ViewHolderCard$$ExternalSyntheticLambda0
                @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean bind$lambda$8$lambda$7$lambda$6$lambda$4;
                    bind$lambda$8$lambda$7$lambda$6$lambda$4 = ViewHolderCard.bind$lambda$8$lambda$7$lambda$6$lambda$4(menuEntries, imageView, menuItem);
                    return bind$lambda$8$lambda$7$lambda$6$lambda$4;
                }
            });
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.investiblecash.viewholders.ViewHolderCard$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PopupMenu.this.show();
                }
            });
        } else {
            z = false;
        }
        imageView2.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bind$lambda$8$lambda$7$lambda$6$lambda$4(List list, ImageView imageView, MenuItem menuItem) {
        Object obj;
        Function1 function1;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Pair) obj).getFirst(), menuItem.getTitle())) {
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair == null || (function1 = (Function1) pair.getSecond()) == null) {
            return true;
        }
        Intrinsics.checkNotNull(imageView);
        function1.invoke(imageView);
        return true;
    }
}
