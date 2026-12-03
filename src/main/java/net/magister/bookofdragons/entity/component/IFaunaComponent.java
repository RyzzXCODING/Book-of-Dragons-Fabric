package net.magister.bookofdragons.entity.component;

public interface IFaunaComponent {
    void onAdd();
    void onRemove();
    void tick();
    void onSync();
}