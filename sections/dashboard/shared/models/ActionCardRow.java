package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionCardRow.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003Je\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "interaction", "Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;", "image", "Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "title", "Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", SentryLogEvent.JsonKeys.BODY, "", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "listItems", "Lcom/moneyfarm/ds/composables/models/ActionCardListItem;", "caption", "<init>", "(Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;Lcom/moneyfarm/ds/composables/models/ActionCardImage;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getInteraction", "()Lcom/moneyfarm/ds/composables/models/ActionCardInteraction;", "getImage", "()Lcom/moneyfarm/ds/composables/models/ActionCardImage;", "getTitle", "()Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", "getBody", "()Ljava/lang/String;", "getTags", "()Ljava/util/List;", "getListItems", "getCaption", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ActionCardRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final String body;
    private final String caption;
    private final ActionCardImage image;
    private final ActionCardInteraction interaction;
    private final List<ActionCardListItem> listItems;
    private final List<Tag> tags;
    private final ActionCardTitle title;

    public ActionCardRow() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ActionCardRow copy$default(ActionCardRow actionCardRow, ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            actionCardInteraction = actionCardRow.interaction;
        }
        if ((i & 2) != 0) {
            actionCardImage = actionCardRow.image;
        }
        if ((i & 4) != 0) {
            actionCardTitle = actionCardRow.title;
        }
        if ((i & 8) != 0) {
            str = actionCardRow.body;
        }
        if ((i & 16) != 0) {
            list = actionCardRow.tags;
        }
        if ((i & 32) != 0) {
            list2 = actionCardRow.listItems;
        }
        if ((i & 64) != 0) {
            str2 = actionCardRow.caption;
        }
        List list3 = list2;
        String str3 = str2;
        List list4 = list;
        ActionCardTitle actionCardTitle2 = actionCardTitle;
        return actionCardRow.copy(actionCardInteraction, actionCardImage, actionCardTitle2, str, list4, list3, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final ActionCardInteraction getInteraction() {
        return this.interaction;
    }

    /* renamed from: component2, reason: from getter */
    public final ActionCardImage getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final ActionCardTitle getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final List<Tag> component5() {
        return this.tags;
    }

    public final List<ActionCardListItem> component6() {
        return this.listItems;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    public final ActionCardRow copy(ActionCardInteraction interaction, ActionCardImage image, ActionCardTitle title, String body, List<Tag> tags, List<ActionCardListItem> listItems, String caption) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        return new ActionCardRow(interaction, image, title, body, tags, listItems, caption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionCardRow)) {
            return false;
        }
        ActionCardRow actionCardRow = (ActionCardRow) other;
        return Intrinsics.areEqual(this.interaction, actionCardRow.interaction) && Intrinsics.areEqual(this.image, actionCardRow.image) && Intrinsics.areEqual(this.title, actionCardRow.title) && Intrinsics.areEqual(this.body, actionCardRow.body) && Intrinsics.areEqual(this.tags, actionCardRow.tags) && Intrinsics.areEqual(this.listItems, actionCardRow.listItems) && Intrinsics.areEqual(this.caption, actionCardRow.caption);
    }

    public int hashCode() {
        ActionCardInteraction actionCardInteraction = this.interaction;
        int hashCode = (actionCardInteraction == null ? 0 : actionCardInteraction.hashCode()) * 31;
        ActionCardImage actionCardImage = this.image;
        int hashCode2 = (hashCode + (actionCardImage == null ? 0 : actionCardImage.hashCode())) * 31;
        ActionCardTitle actionCardTitle = this.title;
        int hashCode3 = (hashCode2 + (actionCardTitle == null ? 0 : actionCardTitle.hashCode())) * 31;
        String str = this.body;
        int hashCode4 = (((((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.tags.hashCode()) * 31) + this.listItems.hashCode()) * 31;
        String str2 = this.caption;
        return hashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ActionCardRow(interaction=" + this.interaction + ", image=" + this.image + ", title=" + this.title + ", body=" + this.body + ", tags=" + this.tags + ", listItems=" + this.listItems + ", caption=" + this.caption + ")";
    }

    public final ActionCardInteraction getInteraction() {
        return this.interaction;
    }

    public final ActionCardImage getImage() {
        return this.image;
    }

    public final ActionCardTitle getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public /* synthetic */ ActionCardRow(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List list, List list2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : actionCardInteraction, (i & 2) != 0 ? null : actionCardImage, (i & 4) != 0 ? null : actionCardTitle, (i & 8) != 0 ? null : str, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? null : str2);
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final List<ActionCardListItem> getListItems() {
        return this.listItems;
    }

    public final String getCaption() {
        return this.caption;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionCardRow(ActionCardInteraction actionCardInteraction, ActionCardImage actionCardImage, ActionCardTitle actionCardTitle, String str, List<Tag> tags, List<ActionCardListItem> listItems, String str2) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.interaction = actionCardInteraction;
        this.image = actionCardImage;
        this.title = actionCardTitle;
        this.body = str;
        this.tags = tags;
        this.listItems = listItems;
        this.caption = str2;
    }
}
